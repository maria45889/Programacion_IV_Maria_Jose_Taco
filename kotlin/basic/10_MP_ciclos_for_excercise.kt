data class SucursalVeterinaria(val nombre: String, val stockVacunas: Int)

fun main() {
    var totalServicios = 0.0
    println("Cotización de paquetes de atención")
    for (paquete in 1..4) {
        val precioOriginal = paquete * 25.0
        val descuento = if (precioOriginal >= 75.0) precioOriginal * 0.10 else 0.0
        val precioFinal = precioOriginal - descuento
        println("Paquete $paquete: total $$precioFinal (descuento $$descuento)")
        totalServicios += precioFinal
    }
    println("Total de los paquetes: $%.2f".format(totalServicios))

    val sucursales = arrayOf(
        SucursalVeterinaria("Norte", 30),
        SucursalVeterinaria("Centro", 65),
        SucursalVeterinaria("Sur", 95),
        SucursalVeterinaria("Valle", 130)
    )
    val pedidoMinimo = 50
    for (sucursal in sucursales) {
        println("\nSucursal: ${sucursal.nombre}; vacunas: ${sucursal.stockVacunas}")
        when {
            sucursal.stockVacunas < 50 -> println("Stock crítico: solicitar reposición")
            sucursal.stockVacunas < 80 -> println("Stock moderado")
            sucursal.stockVacunas < 120 -> println("Stock óptimo")
            else -> println("Sobrestock")
        }
        if (sucursal.stockVacunas >= pedidoMinimo) {
            println("Se pueden reservar $pedidoMinimo vacunas")
            println("Quedarán ${sucursal.stockVacunas - pedidoMinimo}")
        }
    }
}