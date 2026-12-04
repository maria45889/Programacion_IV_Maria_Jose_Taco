data class Paciente(val nombre: String, val especie: String)

fun main() {
    println("Turnos de atención")
    for (turno in 1..5) println("Atendiendo turno #$turno")

    println("Conteo de pacientes pendientes")
    for (pendientes in 5 downTo 1) println("Pacientes por atender: $pendientes")

    println("Registro de dosis")
    for (dosis in 1..9 step 2) println("Revisando dosis número $dosis")

    val precioConsulta = 25
    for (cantidad in 1..5) {
        val total = precioConsulta * cantidad
        println("$cantidad consultas: $$total")
    }
}