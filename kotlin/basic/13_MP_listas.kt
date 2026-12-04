fun calcularTotalServicios(precios: List<Int>): Int {
    var total = 0
    for (precio in precios) {
        total += precio
        if (precio > 30) println("Servicio especializado: $$precio")
    }
    return total
}

fun main() {
    println("SERVICIOS DEL CONSULTORIO VETERINARIO")
    val servicios = listOf("Consulta", "Vacunación", "Desparasitación")
    var numero = 1
    for (servicio in servicios) {
        println("Servicio $numero: $servicio")
        numero++
    }

    val precios = listOf(25, 15, 20, 35)
    println("Total de servicios: $${calcularTotalServicios(precios)}")
}
