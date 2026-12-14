@file:JvmName("App")

fun main() {
    println("COTIZACIÓN DE SERVICIOS VETERINARIOS")
    print("Nombre del tutor: ")
    val tutor = readLine()!!
    print("Nombre de la mascota: ")
    val mascota = readLine()!!
    print("Cantidad de servicios: ")
    val cantidad = readLine()!!.toInt()
    print("Precio por servicio: ")
    val precio = readLine()!!.toDouble()
    print("Presupuesto disponible: ")
    val presupuesto = readLine()!!.toDouble()

    val total = cantidad * precio
    val saldo = presupuesto - total
    println("Tutor: $tutor")
    println("Paciente: $mascota")
    println("Total a pagar: $total")
    println("Presupuesto: $presupuesto")
    println("Saldo restante: $saldo")
}