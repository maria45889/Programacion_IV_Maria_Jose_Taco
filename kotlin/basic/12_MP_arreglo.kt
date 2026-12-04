fun main() {
    println("AGENDA DEL CONSULTORIO VETERINARIO")
    val citasDiarias = arrayOf(8, 5, 0, 12, 4, 7)
    println("Citas del lunes: ${citasDiarias[0]}")
    println("Citas del martes: ${citasDiarias[1]}")
    citasDiarias[2] = 6

    for (citas in citasDiarias) {
        println("Citas registradas: $citas")
        val proyeccion = citas * 2
        println("Proyección para el siguiente periodo: $proyeccion")
        if (proyeccion >= 20) println("Considerar un turno adicional")
    }
}
