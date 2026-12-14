# Curso Kotlin — páginas 13–15

ViewModel, StateFlow, Navigation Compose, Retrofit, animaciones, tema y Clean
Architecture, aplicados al catálogo de productos. Las soluciones de los
ejercicios están en `EJERCICIOS_RESUELTOS_PAGINAS_13-15.md`.

## 13. Estado de pantalla, navegación y API REST

Un `ViewModel` sobrevive a recomposiciones y cambios de configuración. Expón un
estado inmutable (`UiState`) con `StateFlow` y recoge el flujo desde Compose con
`collectAsStateWithLifecycle()`.

```kotlin
data class ProductosUiState(
    val cargando: Boolean = false,
    val productos: List<Producto> = emptyList(),
    val error: String? = null
)

val uiState: StateFlow<ProductosUiState> =
    repositorio.productos
        .map { ProductosUiState(productos = it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProductosUiState())
```

Navigation Compose define destinos con `NavHost` y `composable`. Los argumentos
tipados permiten abrir un detalle con su identificador; el estado de navegación
pertenece al `NavController`, no a una variable global.

```kotlin
NavHost(navController, startDestination = "productos") {
    composable("productos") { PantallaLista() }
    composable(
        "productos/{id}",
        arguments = listOf(navArgument("id") { type = NavType.IntType })
    ) { entrada ->
        PantallaDetalle(entrada.arguments?.getInt("id") ?: return@composable)
    }
}
```

Retrofit define el servicio HTTP; un repositorio separa las llamadas remotas de
la UI. El ViewModel inicia la operación en `viewModelScope` y expone estados de
carga, éxito y error. No hagas solicitudes de red durante una recomposición.

```kotlin
interface ProductosApi {
    @GET("products")
    suspend fun obtenerProductos(): List<ProductoDto>
}

class ProductosRepository(private val api: ProductosApi) {
    suspend fun obtenerProductos(): List<Producto> =
        api.obtenerProductos().map(ProductoDto::toDomain)
}
```

## 14. Animaciones, tema y arquitectura

Compose ofrece APIs declarativas como `animate*AsState` y transiciones para
animar cambios de estado. El tema centraliza colores, tipografía y formas; evita
dispersar valores de diseño por los componentes.

Clean Architecture separa responsabilidades:

- **Presentación:** pantallas, ViewModels y estado de UI.
- **Dominio:** modelos y casos de uso independientes del framework.
- **Datos:** repositorios, DTOs y fuentes remotas o locales.

Las dependencias apuntan hacia el dominio. La UI solicita un caso de uso y no
conoce Retrofit ni el formato de respuesta del servidor.

```kotlin
@Composable
fun ProductoExpandible(expandido: Boolean) {
    val altura by animateDpAsState(
        targetValue = if (expandido) 240.dp else 80.dp,
        label = "alturaProducto"
    )
    Card(Modifier.fillMaxWidth().height(altura)) { /* contenido */ }
}
```

```kotlin
class BuscarProductosUseCase(private val repositorio: ProductosRepository) {
    suspend operator fun invoke(texto: String) =
        repositorio.buscar(texto.trim())
}
```

## 15. Proyecto integrado

El catálogo conecta Navigation Compose, pantallas Compose, ViewModels, casos de
uso, repositorio y API. Modela estados de carga y error explícitamente y prueba
los casos de uso con dependencias controladas. `PantallaAcercaDe` muestra
versionName, versionCode, package y tecnologías usando metadatos reales del
paquete.

## Ejemplos del proyecto

- `app/src/main/java/com/ute/catalogo/model/Producto.kt`: modelo.
- `ui/Paso01_ViewModel.kt` y `viewmodel/ProductosViewModel.kt`: estado y
  ViewModel.
- `ui/Paso02_UiState.kt`: estado explícito de pantalla.
- `ui/Paso03_NavigationTaco.kt`: rutas y argumentos.
- `ui/ListaProductosContent.kt` y `ui/DetalleProductoSimple.kt`: UI de lista y
  detalle.
- `app/src/main/java/com/ute/catalogo/ui/PantallaAcercaDe.kt`: metadatos de
  versión para la página 22.

Los archivos `_mp` contienen la variante paralela del catálogo.
