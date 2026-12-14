fun main() {
    println("OPERADORES EN EL CONSULTORIO VETERINARIO")
    val precioConsulta = 25.0
    val precioVacuna = 15.0
    println("Consulta y vacuna: ${precioConsulta + precioVacuna}")
    println("Diferencia de precios: ${precioConsulta - precioVacuna}")
    println("Dos consultas: ${precioConsulta * 2}")
    println("Consulta dividida en dos pagos: ${precioConsulta / 2}")

    val vacunasRecibidas = 17
    val vacunasPorRefrigerador = 5
    println("Vacunas que sobran: ${vacunasRecibidas % vacunasPorRefrigerador}")
    println("Consulta más dos vacunas: ${precioConsulta + precioVacuna * 2}")

    println("Precios iguales: ${precioConsulta == precioVacuna}")
    println("Precios diferentes: ${precioConsulta != precioVacuna}")
    println("Consulta más costosa: ${precioConsulta > precioVacuna}")
    println("Consulta cuesta al menos 20: ${precioConsulta >= 20}")
    println("Vacuna cuesta menos de 20: ${precioVacuna < 20}")
    println("Vacuna cuesta máximo 15: ${precioVacuna <= 15}")
}