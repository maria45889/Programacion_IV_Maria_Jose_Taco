# Curso Kotlin — páginas 1–10

Material explicativo y ejemplos de fundamentos, orientación a objetos,
colecciones, concurrencia y pruebas. Las soluciones de los ejercicios están en
`EJERCICIOS_RESUELTOS_PAGINAS_01-10.md`; las implementaciones Kotlin ejecutables
están en `app/src/main/java/com/ute/helloword/curso/EjerciciosFundamentos.kt`.

## Configuración de referencia

La guía original propone Kotlin 2.3.0, Android Studio Meerkat 2024.3.2 o
posterior y JVM target 17. Revisa las versiones del catálogo Gradle de cada
proyecto: pueden ser distintas de las versiones de referencia del curso.

## 1. Entorno y primer programa

Kotlin es estáticamente tipado y ofrece interoperabilidad con Java, null safety
en el sistema de tipos y sintaxis concisa. Android Studio incluye el JDK y el
SDK de Android. En un proyecto, el código Kotlin vive en `app/src/main/java` o
`app/src/main/kotlin`; los módulos iniciales del curso también pueden ejecutarse
como programas de consola.

```kotlin
fun main() {
    val nombre: String = "Ana"
    var edad = 20
    println("Hola, $nombre")
    edad++
    println("Edad: $edad")
}
```

`val` declara una referencia de solo lectura y `var` una reasignable. El
compilador suele inferir el tipo; decláralo explícitamente cuando mejore la
claridad. Los tipos numéricos, `Boolean`, `Char` y `String` son tipos con los que
se trabaja directamente, sin conversiones implícitas entre números.

## 2. Control de flujo

`if` y `when` son expresiones: pueden devolver un valor. Los rangos (`..`,
`until`, `downTo`, `step`) y los ciclos `for` y `while` expresan recorridos.

```kotlin
val nivel = 82
val resultado = if (nivel >= 70) "Aprobado" else "Pendiente"

val categoria = when (nivel) {
    in 90..100 -> "Excelente"
    in 70..89 -> "Aprobado"
    in 0..69 -> "Pendiente"
    else -> "Fuera de rango"
}

for (numero in 1..5) println("$numero: $categoria")
```

Usa `when` para hacer explícitas las ramas y `in` para comprobar rangos o
pertenencia. `break` termina un ciclo y `continue` pasa a la siguiente iteración.

## 3. Funciones

Las funciones se declaran con `fun` y pueden estar en el nivel superior del
archivo. El tipo de retorno se infiere para expresiones sencillas; `Unit`
representa la ausencia de un valor útil.

```kotlin
fun precioConImpuesto(precio: Double, tasa: Double = 0.15): Double =
    precio * (1 + tasa)

fun String.esCorreo(): Boolean = contains('@')

infix fun Int.por(otro: Int): Int = this * otro

val total = precioConImpuesto(precio = 100.0)
val producto = 6 por 7
```

Los parámetros por defecto y con nombre hacen las llamadas más legibles. Una
función de extensión aporta una operación a un tipo sin modificar su clase;
`infix` permite una llamada entre dos valores cuando la firma cumple sus
restricciones.

## 4. Null safety

Un tipo es no nullable por defecto. Añade `?` únicamente cuando el valor puede
faltar. El compilador obliga a tratar ese caso.

```kotlin
fun inicial(nombre: String?): Char? =
    nombre?.trim()?.firstOrNull()

val etiqueta = inicial(null)?.toString() ?: "Sin inicial"
```

`?.` encadena una operación solo si el receptor existe; `?:` proporciona un
valor alternativo. Evita `!!`: convierte un dato nullable a no nullable
forzadamente y puede provocar `NullPointerException`. Después de una comprobación
de tipo o de null, Kotlin puede aplicar smart cast cuando la referencia no cambia.

`lateinit` difiere la inicialización de propiedades `var` no nullable; `lazy`
calcula una propiedad `val` la primera vez que se consulta. Las scope functions
(`let`, `run`, `with`, `apply`, `also`) ejecutan bloques sobre un receptor y
devuelven el receptor o el resultado del bloque; elige una según ese retorno y
evita encadenarlas sin necesidad.

```kotlin
class Servicio {
    lateinit var nombre: String
    val configuracion by lazy { cargarConfiguracion() }
}

val texto = entrada?.let { it.trim().uppercase() } ?: "VACÍO"
val constructor = StringBuilder().apply { append("Kotlin") }
```

## 5. Clases y principios de OOP

Una clase agrupa estado y comportamiento. El constructor primario permite
declarar propiedades directamente; `private` y otros modificadores controlan
el acceso.

```kotlin
data class Producto(
    val id: Int,
    val nombre: String,
    var stock: Int
)

class Inventario(private val productos: MutableList<Producto>) {
    fun buscar(id: Int): Producto? = productos.find { it.id == id }
}
```

La abstracción expone lo relevante; la encapsulación protege invariantes; la
herencia permite especializar una clase abierta; el polimorfismo ofrece una
misma operación con implementaciones distintas. Prefiere composición cuando
una relación “tiene un” describe mejor el modelo que la herencia.

## 6. Herencia, interfaces y sealed classes

Las clases y funciones son finales por defecto. Marca con `open` aquello que
puede heredarse. Una interfaz declara capacidades que varias clases pueden
implementar. Las clases `sealed` restringen las variantes conocidas y permiten
un `when` exhaustivo.

```kotlin
interface Identificable {
    val id: Int
}

sealed interface EstadoCarga {
    data object Cargando : EstadoCarga
    data class Listo(val cantidad: Int) : EstadoCarga
    data class Error(val mensaje: String) : EstadoCarga
}

fun mensaje(estado: EstadoCarga): String = when (estado) {
    EstadoCarga.Cargando -> "Cargando…"
    is EstadoCarga.Listo -> "Elementos: ${estado.cantidad}"
    is EstadoCarga.Error -> estado.mensaje
}
```

`data class` genera funciones útiles para modelos de datos. `object` crea una
instancia única; `enum class` representa un conjunto fijo de constantes.

## 7. Colecciones y operaciones funcionales

`List`, `Set` y `Map` son interfaces de colecciones de solo lectura; usa sus
variantes `Mutable*` cuando debas modificar la colección. Operaciones como
`map`, `filter`, `sortedBy`, `groupBy`, `associateBy` y `fold` producen
transformaciones expresivas.

```kotlin
data class Alumno(val nombre: String, val nota: Int)

val aprobados = alumnos
    .filter { it.nota >= 70 }
    .sortedBy { it.nombre }
    .map { it.nombre }

val porNombre = alumnos.associateBy { it.nombre }
```

Una `Sequence` evalúa las transformaciones de forma perezosa y puede reducir
intermedios al encadenar operaciones sobre conjuntos grandes. Para colecciones
pequeñas, una lista suele ser más sencilla.

## 8. Lambdas, genéricos y alias

Una lambda es una función anónima. Una función de orden superior recibe o
devuelve funciones; los tipos genéricos permiten reutilizar algoritmos con
seguridad de tipos.

```kotlin
fun <T, R> transformar(elementos: List<T>, accion: (T) -> R): List<R> =
    elementos.map(accion)

val longitudes = transformar(listOf("Kotlin", "Compose")) { it.length }
typealias Validador<T> = (T) -> Boolean
```

Cuando el último parámetro es una lambda, Kotlin permite escribirla fuera de los
paréntesis. `typealias` mejora la legibilidad de un tipo compuesto, pero no crea
un tipo nuevo.

## 9. Coroutines y Flow

Las coroutines permiten suspender una operación sin bloquear el hilo. `launch`
inicia trabajo sin resultado directo; `async` devuelve un `Deferred` cuyo valor
se obtiene con `await`. En Android, usa un scope ligado al ciclo de vida, como
`viewModelScope`, para cancelar trabajo cuando corresponde.

```kotlin
viewModelScope.launch {
    val resultado = repositorio.cargar()
    estado.value = resultado
}
```

Una función `suspend` puede suspenderse y reanudarse. `Flow` representa una
secuencia asíncrona de valores; `StateFlow` conserva un valor actual y resulta
adecuado para estado de UI.

```kotlin
val estado: StateFlow<UiState> =
    repositorio.observar()
        .map(::convertirAUiState)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState())
```

`launch` sirve para trabajo sin resultado; usa `async` cuando dos operaciones
concurrentes deban devolver valores con `await`. Propaga o representa errores
de forma explícita con operadores como `catch`.
Evita bloquear el hilo principal y evita scopes globales sin dueño.

## 10. Pruebas

Las pruebas unitarias se organizan en `src/test`. Una prueba debe verificar un
comportamiento observable, no detalles internos. JUnit ofrece anotaciones y
aserciones; Kotest aporta estilos de especificación y matchers; MockK permite
simular dependencias. Para coroutines, `runTest` controla el scheduler de
pruebas.

```kotlin
@Test
fun `aplica la tasa de impuesto`() {
    assertEquals(115.0, precioConImpuesto(100.0), 0.001)
}
```

Para coroutines, `runTest` avanza el scheduler de pruebas sin esperas reales.
MockK configura colaboraciones suspendidas; Kotest permite expresar el caso con
un estilo de especificación:

```kotlin
@Test
fun `carga datos de forma suspendida`() = runTest {
    val resultado = repositorio.cargar()
    assertEquals("ok", resultado)
}

// Kotest: test("precio con impuesto") { ... }
// MockK: coEvery { api.obtener() } returns respuesta
```

Para un `StateFlow`, inicia la recolección en el scope de prueba, actualiza el
estado o el fake y verifica los valores emitidos. Usa fakes sencillos cuando
sean más claros que un mock; reserva los mocks para aislar interacciones.
