package com.ute.helloword.curso

import java.io.File
import java.util.Locale

data class Conversiones(val entero: Int?, val decimal: Double?, val largo: Long?)

fun convertirNumero(entrada: String): Conversiones =
    Conversiones(entrada.toIntOrNull(), entrada.toDoubleOrNull(), entrada.toLongOrNull())

data class Operaciones(val suma: Int, val resta: Int, val producto: Int, val cociente: Double?, val modulo: Int)

fun operar(x: Int, y: Int) = Operaciones(
    suma = x + y,
    resta = x - y,
    producto = x * y,
    cociente = if (y == 0) null else x.toDouble() / y,
    modulo = if (y == 0) 0 else x % y
)

enum class TipoServicio(val precio: Double) { CONSULTA(40.0), LABORATORIO(75.0), IMAGEN(120.0) }
enum class TipoPaciente { GENERAL, PEDIATRICO, ADULTO_MAYOR }
enum class NivelSeguro(val cobertura: Double) { NINGUNO(0.0), BASICO(0.25), COMPLETO(0.6) }

data class ServicioFacturado(val tipo: TipoServicio, val paciente: TipoPaciente, val seguro: NivelSeguro) {
    val bruto: Double get() = tipo.precio
    val neto: Double
        get() {
            val ajustePaciente = when (paciente) {
                TipoPaciente.GENERAL -> 1.0
                TipoPaciente.PEDIATRICO, TipoPaciente.ADULTO_MAYOR -> 0.9
            }
            return bruto * ajustePaciente * (1.0 - seguro.cobertura)
        }
}

data class ResumenFactura(val servicios: List<ServicioFacturado>, val descuento: Double = 0.0) {
    val montoBruto: Double get() = servicios.sumOf { it.bruto }
    val montoNeto: Double get() = (servicios.sumOf { it.neto } * (1.0 - descuento.coerceIn(0.0, 1.0)))
}

data class PacienteTurno(val nombre: String, val prioridad: String)
data class CitaAsignada(val paciente: PacienteTurno, val hora: Int)
data class AgendaMedico(val medico: Int, val citas: List<CitaAsignada>) {
    val ocupacion: Int get() = citas.size * 100 / 8
}
data class ResultadoAgenda(val agendas: List<AgendaMedico>, val espera: List<PacienteTurno>)

fun asignarTurnos(pacientes: List<PacienteTurno>): ResultadoAgenda {
    val agendas = List(3) { mutableListOf<CitaAsignada>() }
    val espera = mutableListOf<PacienteTurno>()
    pacientes.sortedBy { it.prioridad.filter(Char::isDigit).toIntOrNull() ?: Int.MAX_VALUE }
        .forEach { paciente ->
            val medico = agendas.indices
                .filter { agendas[it].size < 8 }
                .minByOrNull { agendas[it].size }
            if (medico == null) {
                espera += paciente
            } else {
                agendas[medico] += CitaAsignada(paciente, hora = 8 + agendas[medico].size)
            }
        }
    return ResultadoAgenda(
        agendas.mapIndexed { index, citas -> AgendaMedico(index + 1, citas.toList()) },
        espera
    )
}

fun Int.factorial(): Long {
    require(this >= 0) { "El factorial solo está definido para enteros no negativos." }
    tailrec fun calcular(restante: Int, acumulado: Long): Long =
        if (restante <= 1) acumulado else calcular(restante - 1, acumulado * restante)
    return calcular(this, 1L)
}

fun validarContrasena(pass: String): List<String> {
    fun longitudValida() = pass.length >= 8
    fun tieneMayuscula() = pass.any(Char::isUpperCase)
    fun tieneNumero() = pass.any(Char::isDigit)
    fun tieneSimbolo() = pass.any { !it.isLetterOrDigit() }
    return buildList {
        if (!longitudValida()) add("Debe tener al menos 8 caracteres.")
        if (!tieneMayuscula()) add("Debe incluir una mayúscula.")
        if (!tieneNumero()) add("Debe incluir un número.")
        if (!tieneSimbolo()) add("Debe incluir un símbolo.")
    }
}

infix fun Int.entre(rango: IntRange): Boolean = this in rango

fun formatearResultado(valor: String, prefijo: String = "Resultado", mayusculas: Boolean = false): String {
    val texto = if (mayusculas) valor.uppercase() else valor
    return "$prefijo: $texto"
}

fun String.capitalizar(): String =
    trim().replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

fun construirParrafo(vararg lineas: String): String = lineas.joinToString("\n") { it.capitalizar() }

fun procesarTexto(entrada: String?): String =
    entrada?.trim()?.takeIf(String::isNotEmpty)?.uppercase()?.take(20) ?: "[vacío]"

data class ConexionBD(
    var host: String = "localhost",
    var puerto: Int = 5432,
    var usuario: String = "",
    var contrasena: String = "",
    var baseDatos: String = ""
)

fun configuracionesBD(): Pair<ConexionBD, ConexionBD> {
    val desarrollo = ConexionBD().apply {
        host = "localhost"
        usuario = "dev"
        contrasena = "dev-only"
        baseDatos = "productos_dev"
    }
    val produccion = ConexionBD().apply {
        host = "db.example.invalid"
        usuario = "app"
        contrasena = ""
        baseDatos = "productos"
    }
    return desarrollo to produccion
}

fun procesarNumeros(entrada: String, log: (String) -> Unit = ::println): Int {
    val partes = entrada.split(',').also { log("partes=$it") }
    val numeros = partes.mapNotNull(String::toIntOrNull).also { log("válidos=$it") }
    val pares = numeros.filter { it % 2 == 0 }.also { log("pares=$it") }
    return pares.sum().also { log("suma=$it") }
}

class CacheServicio(private val host: String) {
    lateinit var cliente: String
        private set
    val configuracion: String by lazy { cargarConfiguracion() }

    fun conectar(): String = "Conectado a $host".also { cliente = it }
    private fun cargarConfiguracion(): String = "Configuración para $host".also { println("Cargando...") }
}

class CuentaBancaria(saldoInicial: Double = 0.0) {
    var saldo: Double = saldoInicial
        private set
    private val historial = mutableListOf<String>()

    init {
        require(saldoInicial >= 0.0)
    }

    fun depositar(monto: Double) {
        require(monto > 0.0)
        saldo += monto
        historial += "Depósito: +${"%.2f".format(Locale.US, monto)}"
    }

    fun retirar(monto: Double): Boolean {
        require(monto > 0.0)
        if (monto > saldo) return false
        saldo -= monto
        historial += "Retiro: -${"%.2f".format(Locale.US, monto)}"
        return true
    }

    fun verHistorial(): List<String> = historial.toList()
}

data class Punto(val x: Double, val y: Double)
fun Punto.distanciaA(otro: Punto): Double = kotlin.math.hypot(x - otro.x, y - otro.y)
fun Punto.trasladar(dx: Double, dy: Double) = Punto(x + dx, y + dy)
fun Punto.escalar(factor: Double) = Punto(x * factor, y * factor)

enum class Semaforo {
    ROJO, AMARILLO, VERDE;
    fun siguiente(): Semaforo = entries[(ordinal + 1) % entries.size]
}

class Conexion private constructor(val host: String, val puerto: Int, val activa: Boolean) {
    companion object {
        fun crearHttp(host: String, puerto: Int = 80) = Conexion(host, puerto, true)
        fun crearHttps(host: String, puerto: Int = 443) = Conexion(host, puerto, true)
    }
}

abstract class Vehiculo(open val velocidadMax: Int) {
    abstract fun mover(): String
}

open class Coche(override val velocidadMax: Int = 180) : Vehiculo(velocidadMax) {
    override fun mover() = "El coche avanza."
}
class Moto(override val velocidadMax: Int = 160) : Vehiculo(velocidadMax) {
    override fun mover() = "La moto avanza."
}
class Bicicleta(override val velocidadMax: Int = 35) : Vehiculo(velocidadMax) {
    override fun mover() = "La bicicleta avanza."
}
interface Electrico { fun cargar(): String }
class CocheElectrico(override val velocidadMax: Int = 150) : Coche(velocidadMax), Electrico {
    override fun cargar() = "Batería cargando."
}

sealed interface ResultadoOperacion<out T> {
    data class Success<T>(val valor: T) : ResultadoOperacion<T>
    data class Failure(val exception: Exception) : ResultadoOperacion<Nothing>
    data object Loading : ResultadoOperacion<Nothing>
}

fun dividirSeguro(a: Int, b: Int): ResultadoOperacion<Int> =
    if (b == 0) ResultadoOperacion.Failure(ArithmeticException("División por cero"))
    else ResultadoOperacion.Success(a / b)

interface Ordenable<T> { fun compararCon(otro: T): Int }
data class Temperatura(val celsius: Double) : Ordenable<Temperatura> {
    override fun compararCon(otro: Temperatura) = celsius.compareTo(otro.celsius)
}
data class ProductoOrdenable(val nombre: String, val precio: Double) : Ordenable<ProductoOrdenable> {
    override fun compararCon(otro: ProductoOrdenable) = precio.compareTo(otro.precio)
}
fun <T : Ordenable<T>> ordenar(elementos: List<T>): List<T> =
    elementos.sortedWith { primero, segundo -> primero.compararCon(segundo) }

interface Logger { fun log(msg: String) }
class ConsoleLogger : Logger { override fun log(msg: String) = println(msg) }
class FileLogger(private val archivo: File) : Logger {
    override fun log(msg: String) {
        archivo.appendText("$msg\n")
    }
}
class ServicioUsuarios(logger: Logger) : Logger by logger

fun estadisticasTexto(texto: String): Triple<Map<Char, List<Char>>, List<Pair<String, Int>>, Double> {
    val frecuencias = texto.filterNot(Char::isWhitespace).groupBy { it }
    val palabras = Regex("""[\p{L}\p{N}]+""").findAll(texto)
        .map { it.value.lowercase() }
        .groupingBy { it }
        .eachCount()
        .toList()
        .sortedByDescending { it.second }
        .take(5)
    val letras = texto.filter(Char::isLetter)
    val porcentajeVocales = if (letras.isEmpty()) 0.0
    else letras.count { it.lowercaseChar() in "aeiouáéíóú" } * 100.0 / letras.length
    return Triple(frecuencias, palabras, porcentajeVocales)
}

data class Contacto(
    val nombre: String,
    val email: String,
    val telefono: String,
    val etiquetas: Set<String>
)
class AgendaContactos(private val contactos: List<Contacto>) {
    fun buscarNombre(parcial: String) = contactos.filter { it.nombre.contains(parcial, ignoreCase = true) }
    fun porEtiqueta(etiqueta: String) = contactos.filter { contacto ->
        contacto.etiquetas.any { it.equals(etiqueta, ignoreCase = true) }
    }
    fun agruparPorInicial() = contactos.groupBy { it.nombre.firstOrNull()?.uppercaseChar() ?: '#' }
    fun exportarEmails() = contactos.associate { it.nombre to it.email }
}

data class Pedido(val id: Int, val total: Double, val pagado: Boolean)
fun primerosPedidos(pedidos: List<Pedido>): List<Pedido> = pedidos.asSequence()
    .filter { it.pagado && it.total > 100.0 }
    .sortedByDescending { it.total }
    .take(3)
    .toList()

fun collatz(inicio: Long): List<Long> {
    require(inicio > 0)
    return generateSequence(inicio) { actual ->
        when {
            actual == 1L -> null
            actual % 2L == 0L -> actual / 2L
            else -> Math.addExact(Math.multiplyExact(actual, 3L), 1L)
        }
    }.toList()
}
fun inicioCollatzMasLargo(hasta: Int): Int {
    require(hasta >= 1)
    return (1..hasta).maxBy { collatz(it.toLong()).size }
}

fun <A, B, C> componer(f: (A) -> B, g: (B) -> C): (A) -> C = { valor -> g(f(valor)) }

class Pila<T> {
    private val elementos = mutableListOf<T>()
    private val historialInterno = mutableListOf<String>()
    private val deshacer = mutableListOf<List<T>>()
    val historial: List<String> get() = historialInterno.toList()

    fun apilar(valor: T) {
        deshacer += elementos.toList()
        elementos += valor
        historialInterno += "apilar"
    }

    fun desapilar(): T? {
        if (elementos.isEmpty()) return null
        deshacer += elementos.toList()
        historialInterno += "desapilar"
        return elementos.removeAt(elementos.lastIndex)
    }

    fun deshacerUltimo(): Boolean {
        val previo = deshacer.removeLastOrNull() ?: return false
        elementos.clear()
        elementos.addAll(previo)
        historialInterno.removeLastOrNull()
        return true
    }

    fun elementos(): List<T> = elementos.toList()
}

class FiltroCompuesto<T>(vararg filtros: (T) -> Boolean) {
    private val reglas = filtros.toList()
    fun cumpleTodos(elemento: T): Boolean = reglas.all { it(elemento) }
    fun cumpleAlguno(elemento: T): Boolean = reglas.any { it(elemento) }
}

inline fun <reified T> List<Any>.obtenerPrimero(): T? = firstNotNullOfOrNull { it as? T }

class TemperaturaAmbiente(celsiusInicial: Double) {
    var celsius: Double = celsiusInicial
        set(value) {
            require(value >= -273.15) { "La temperatura no puede ser menor que el cero absoluto." }
            field = value
        }
    val fahrenheit: Double get() = celsius * 9.0 / 5.0 + 32.0
    val kelvin: Double get() = celsius + 273.15
    val descripcion: String
        get() = when {
            celsius < 0 -> "Bajo cero"
            celsius < 20 -> "Fría"
            celsius < 30 -> "Templada"
            else -> "Caliente"
        }

    init {
        require(celsiusInicial >= -273.15)
    }
}

fun fizzBuzz(n: Int): String = when {
    n % 15 == 0 -> "FizzBuzz"
    n % 3 == 0 -> "Fizz"
    n % 5 == 0 -> "Buzz"
    else -> n.toString()
}
