fun main() {
    val especie = 2
    when (especie) {
        1 -> println("Especie: perro")
        2 -> println("Especie: gato")
        3 -> println("Especie: otra")
        else -> println("Especie no registrada")
    }

    print("Día de la semana (1-7): ")
    val dia = readLine()!!.toInt()
    when (dia) {
        in 1..5 -> println("Atención regular en el consultorio")
        6, 7 -> println("Horario de fin de semana")
        else -> println("Día no válido")
    }

    print("Temperatura de la mascota: ")
    val temperatura = readLine()!!.toDouble()
    when {
        temperatura < 36.0 -> println("Registrar temperatura baja")
        temperatura < 39.5 -> println("Registrar temperatura en rango de revisión")
        else -> println("Avisar al veterinario para valoración")
    }

    val citaConfirmada = true
    val veterinarioDisponible = true
    when {
        citaConfirmada && veterinarioDisponible -> println("Cita confirmada en Huellitas")
        !citaConfirmada -> println("Falta confirmar la cita")
        else -> println("No hay veterinario disponible")
    }
}