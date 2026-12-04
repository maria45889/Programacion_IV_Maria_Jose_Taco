data class Mascota(val nombre: String, val disponibleParaAtencion: Boolean)
data class Paciente(val nombre: String, val temperatura: Double)
data class Cita(val cantidad: Int, val pagoConfirmado: Boolean, val fichaCompleta: Boolean)

fun main() {
    val mascota = Mascota("Luna", true)
    if (mascota.disponibleParaAtencion) println("Registrar cita para ${mascota.nombre}")

    val precios = arrayOf(15, 20, 25, 35, 50)
    if (precios[4] >= 40) println("Servicio especializado") else println("Servicio básico")

    val consultasDiarias = arrayOf(8, 6, 9)
    val promedio = (consultasDiarias[0] + consultasDiarias[1] + consultasDiarias[2]) / 3
    println("Promedio de consultas: $promedio")
    println(if (promedio >= 7) "Meta de atención cumplida" else "Meta de atención pendiente")

    val paciente = Paciente("Michi", 39.2)
    if (paciente.temperatura >= 39.5) println("Requiere revisión prioritaria")
    else if (paciente.temperatura >= 38.0) println("Registrar temperatura y continuar revisión")
    else println("Consultar al veterinario sobre la temperatura")

    val cita = Cita(1, true, false)
    if (cita.cantidad > 0 && cita.pagoConfirmado) {
        if (cita.fichaCompleta) println("Atención autorizada")
        else println("Completar la ficha antes de la atención")
    } else println("Confirmar la cita y el pago")
}