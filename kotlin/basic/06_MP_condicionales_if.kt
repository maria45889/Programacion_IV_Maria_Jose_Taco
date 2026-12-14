fun main() {
    println("CONTROL DE INSUMOS DEL CONSULTORIO")
    var vacunas = 80
    if (vacunas >= 50) println("Hay vacunas suficientes para atender")

    vacunas = 30
    if (vacunas >= 50) {
        println("Stock suficiente")
    } else {
        println("Solicitar reposición de vacunas")
    }

    vacunas = 70
    if (vacunas >= 100) {
        println("Stock óptimo")
    } else if (vacunas >= 50) {
        println("Stock moderado")
    } else {
        println("Stock bajo")
    }

    val consultorioAbierto = true
    if (vacunas >= 50) {
        if (consultorioAbierto) println("Se pueden agendar pacientes")
        else println("El consultorio está cerrado")
    } else {
        println("No se pueden agendar vacunaciones hasta reponer el stock")
    }
}