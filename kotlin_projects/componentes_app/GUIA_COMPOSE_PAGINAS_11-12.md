# Curso Kotlin — páginas 11–12

Fundamentos de Jetpack Compose y componentes Material 3. Las soluciones de los
ejercicios están en `EJERCICIOS_RESUELTOS_PAGINAS_11-12.md`.

## 11. Compose: UI declarativa y estado

Compose describe la interfaz como funciones `@Composable` del estado actual. Si
el estado observado cambia, Compose recompone las funciones que lo leen. No
modifiques vistas manualmente: actualiza el estado y deja que la UI refleje el
nuevo valor.

```kotlin
@Composable
fun Saludo(nombre: String) {
    Text("Hola, $nombre", style = MaterialTheme.typography.headlineMedium)
}

@Composable
fun Contador() {
    var valor by rememberSaveable { mutableIntStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Pulsaciones: $valor")
        Button(onClick = { valor++ }) { Text("Sumar") }
    }
}
```

`remember` conserva un valor durante recomposiciones; `rememberSaveable` también
puede restaurar valores guardables después de cambios de configuración. Mantén
el estado cerca de quien lo usa y elévalo al ancestro común cuando varias
funciones necesiten leerlo o cambiarlo (state hoisting):

```kotlin
@Composable
fun BotonContador(valor: Int, alPulsar: () -> Unit) {
    Button(onClick = alPulsar) { Text("Pulsaciones: $valor") }
}
```

Los `Modifier` describen tamaño, espacio, interacción y apariencia. El orden
importa: aplica `clip` antes de `background` si quieres recortar el fondo.
`Column` apila verticalmente, `Row` organiza horizontalmente y `Box` superpone
contenido.

## 12. Material 3 y componentes

`MaterialTheme` provee colores, tipografía y formas. Usa los componentes
Material 3 para mantener una interacción coherente:

```kotlin
@Composable
fun CampoBusqueda(valor: String, alCambiar: (String) -> Unit) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        label = { Text("Buscar") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}
```

`Card` agrupa información; `LazyColumn` crea listas desplazables bajo demanda;
`Scaffold` coordina barras, FAB, snackbar y contenido con sus insets. `NavigationBar`
presenta destinos de nivel superior. `AlertDialog` solicita una decisión breve;
`Dialog` admite formularios personalizados; `SnackbarHost` comunica resultados
temporales. Usa `Modifier` para tamaño y espaciado y `contentDescription` para
describir iconos con significado.

```kotlin
@Composable
fun ListaNombres(nombres: List<String>) {
    LazyColumn {
        items(nombres) { nombre ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Text(nombre, Modifier.padding(16.dp))
            }
        }
    }
}
```

## Ejemplos del proyecto

- `app/src/main/java/com/ute/componentes/ui/components/Paso01_TextField.kt`:
  campo editable y estado.
- `Paso02_Card.kt`: tarjetas Material.
- `Paso03_LazyColumn.kt`: lista perezosa.
- `Paso04_Scaffold.kt`: estructura de pantalla.
- `Paso05_NavBar.kt`: navegación inferior.
- `Paso06_Dialogos.kt`: diálogos y feedback.

Los ejemplos con sufijo `_mp` conservan la variante paralela del proyecto.
