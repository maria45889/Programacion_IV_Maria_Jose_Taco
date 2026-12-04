@file:JvmName("App")

fun main() {
    println("CONSULTORIO VETERINARIO HUELLITAS")
    print("Nombre del tutor: ")
    val tutor = readLine()!!
    print("Nombre de la mascota: ")
    val mascota = readLine()!!
    print("Consultas realizadas hoy: ")
    val consultas = readLine()!!.toInt()
    print("Vacunas aplicadas hoy: ")
    val vacunas = readLine()!!.toInt()

    println("Resumen de atención")
    println("Tutor: $tutor")
    println("Paciente: $mascota")
    println("Atenciones registradas: ${consultas + vacunas}")

    print("Stock inicial de vacunas: ")
    val stockInicial = readLine()!!.toInt()
    print("Vacunas utilizadas: ")
    val vacunasUtilizadas = readLine()!!.toInt()
    println("Vacunas disponibles: ${stockInicial - vacunasUtilizadas}")
}