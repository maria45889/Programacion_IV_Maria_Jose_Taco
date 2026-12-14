fun iniciarConsultorio() {
    println("Iniciando Consultorio Veterinario Huellitas")
    println("Cargando agenda e inventario")
    println("3")
    println("2")
    println("1")
    println("Consultorio listo para atender")
}

fun registrarConsulta(mascota: String, servicio: String, precio: Int) {
    println("Paciente: $mascota; servicio: $servicio; total: $$precio")
}

fun calcularDescuento(precio: Double): Double = if (precio >= 100) precio * 0.15 else 0.0

fun calcularVacunasDisponibles(lotes: Array<Int>): Int {
    var total = 0
    for (cantidad in lotes) total += cantidad
    return total
}

fun main() {
    iniciarConsultorio()
    registrarConsulta("Luna", "Consulta general", 25)
    registrarConsulta("Michi", "Vacunación", 15)
    println("Descuento para el tutor: $${calcularDescuento(120.0)}")
    val stock = calcularVacunasDisponibles(arrayOf(30, 50, 60))
    println("Vacunas disponibles en total: $stock")
}