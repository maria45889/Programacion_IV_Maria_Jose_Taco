const val STOCK_MAXIMO = 100

fun main() {
    var vacunas: Int = 12
    println("Vacunas disponibles: $vacunas")
    vacunas = 10
    println("Vacunas después de atender pacientes: $vacunas")

    val mascotasAtendidas: Int = 25
    val numeroHistoria: Long = 1234567890123L
    val descuento: Float = 10.5f
    val precioConsulta: Double = 25.00
    val inicialMascota: Char = 'L'
    val pacienteActivo: Boolean = true
    val nombreMascota: String = "Luna"

    println("Mascotas atendidas: $mascotasAtendidas")
    println("Número de historia: $numeroHistoria")
    println("Descuento: $descuento%")
    println("Precio de consulta: $precioConsulta")
    println("Inicial de la mascota: $inicialMascota")
    println("Paciente activo: $pacienteActivo")
    println("Paciente: $nombreMascota")
    println("Stock máximo de vacunas: $STOCK_MAXIMO")
}