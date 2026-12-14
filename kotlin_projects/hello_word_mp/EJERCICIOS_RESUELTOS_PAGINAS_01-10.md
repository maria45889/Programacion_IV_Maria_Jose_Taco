# Ejercicios resueltos — páginas 1–10

Las funciones ejecutables de sintaxis, OOP, colecciones y genéricos están en
`app/src/main/java/com/ute/helloword/curso/EjerciciosFundamentos.kt`. Este
archivo completa los ejercicios que necesitan coroutines, ViewModel o
herramientas de testing.

## Páginas 1–2: entrada, operadores y control de flujo

`convertirNumero(texto)` usa `toIntOrNull`, `toDoubleOrNull` y `toLongOrNull`;
un texto inválido produce `null`. `operar(x, y)` devuelve suma, resta,
producto, cociente real y módulo, y representa división por cero con cociente
`null`. Comprueba en el REPL:

```kotlin
"kotlin 2.3.0".split(" ")
(1..10).filter { it % 2 == 0 }
mapOf("a" to 1, "b" to 2).values.sum()
```

`ServicioFacturado`, `ResumenFactura` y `asignarTurnos` contienen la lógica de
los ejercicios de facturación y agenda médica. El turno usa prioridades P1–P4,
reparte cada paciente al médico con menos citas y limita cada agenda a ocho
citas entre las 08:00 y las 16:00. Los importes de cobertura son valores de
ejemplo que se pueden ajustar a las reglas de la clínica.

## Páginas 3–4: funciones, null safety y scope functions

`Int.factorial()` usa `tailrec`; `validarContrasena` devuelve las reglas
incumplidas; `entre`, `formatearResultado` y `construirParrafo` resuelven los
ejercicios de infix, argumentos nombrados y DSL de texto. `procesarTexto(null)`
y `procesarTexto(" ")` devuelven `"[vacío]"`; el resto se limpia, convierte a
mayúsculas y limita a 20 caracteres.

`configuracionesBD()` crea objetos con `apply`; la contraseña de producción se
deja vacía para que se inyecte desde configuración privada, nunca se guarda en
el código. `procesarNumeros` registra cada paso con `also`. `CacheServicio`
inicializa `cliente` al conectar y calcula la configuración una sola vez al
primer acceso.

## Páginas 5–8: OOP, colecciones y genéricos

`CuentaBancaria` conserva privado el historial y entrega una copia de solo
lectura. `Punto`, `Semaforo` y `Conexion` cubren extensiones, ciclo de estados
y factories. El archivo Kotlin también contiene vehículos polimórficos,
`ResultadoOperacion`, `Ordenable<T>`, delegación de `Logger`, estadísticas,
agenda de contactos, pipeline de pedidos, Collatz, composición, pila reversible,
filtros compuestos y `obtenerPrimero<T>()`.

```kotlin
check(10.factorial() == 3_628_800L)
check(5 entre 1..10)
check(procesarNumeros("1,2,abc,4,5,xyz", log = {}) == 6)
check(collatz(6) == listOf(6, 3, 10, 5, 16, 8, 4, 2, 1))
val primeroTexto: String? = listOf(1, "hola", 2.5, "mundo", true).obtenerPrimero()
```

## Página 9: coroutines, Flow, StateFlow y caché

Estas soluciones necesitan `kotlinx-coroutines-core`; en Android se debe usar
un scope de ciclo de vida, no `GlobalScope`.

```kotlin
suspend fun compararDescargas(): Pair<Long, Long> {
    val secuencial = measureTimeMillis {
        listOf(700L, 500L, 900L, 300L, 600L).forEach { delay(it) }
    }
    val concurrente = measureTimeMillis {
        coroutineScope {
            listOf(700L, 500L, 900L, 300L, 600L)
                .map { tiempo -> async { delay(tiempo) } }
                .awaitAll()
        }
    }
    return secuencial to concurrente
}

fun temperaturas(): Flow<Double> = flow {
    for (lectura in listOf(22.0, 31.2, 24.0, 12.4, 28.0, 35.1, 21.0)) {
        emit(lectura)
        delay(500)
    }
}

suspend fun primerasAnomalias(): List<Double> =
    withTimeoutOrNull(10_000) {
        temperaturas().filter { it !in 15.0..30.0 }.take(3).toList()
    }.orEmpty()
```

Para el historial del contador, el ViewModel mantiene `_historial` y agrega el
nuevo valor conservando solo cinco entradas:

```kotlin
private val _historial = MutableStateFlow<List<Int>>(emptyList())
val historial: StateFlow<List<Int>> = _historial.asStateFlow()
private fun registrar(valor: Int) {
    _historial.update { (it + valor).takeLast(5) }
}
```

El repositorio emite primero el caché y luego reemplaza el valor con la
respuesta de red:

```kotlin
fun observarProductos(): Flow<List<Producto>> = flow {
    cache?.let { emit(it) }
    val remotos = api.obtenerProductos()
    cache = remotos
    emit(remotos)
}.flowOn(Dispatchers.IO)
```

## Página 10: pruebas

`EjerciciosFundamentosTest.kt` cubre factorial, contraseña, deshacer,
capacidad/prioridad de turnos, conversiones de temperatura, límites y FizzBuzz.
Las pruebas restantes se pueden escribir con JUnit 5:

```kotlin
@ParameterizedTest
@CsvSource("3,Fizz", "5,Buzz", "15,FizzBuzz", "7,7")
fun fizzBuzzParametrizado(entrada: Int, esperado: String) {
    assertEquals(esperado, fizzBuzz(entrada))
}

@Test
fun rechazaTemperaturaMenorAlCeroAbsoluto() {
    val temperatura = TemperaturaAmbiente(0.0)
    assertThrows(IllegalArgumentException::class.java) {
        temperatura.celsius = -273.16
    }
}
```

`@ParameterizedTest` y `@CsvSource` requieren JUnit 5. Para ViewModel, recopila
`historial.take(5).toList()` dentro de `runTest`. Para MockK, configura
`coEvery { repositorio.buscar("Ana") } returns usuarios`, llama al servicio y
verifica con `coVerify`; ante una validación fallida, comprueba con
`coVerify(exactly = 0)` que `repositorio.guardar` no se invoque.
