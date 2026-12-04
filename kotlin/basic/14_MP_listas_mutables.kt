fun main() {
    val pacientes = mutableListOf("Luna - perro", "Michi - gato", "Toby - perro")
    var opcion: Int
    do {
        println("\n--- Agenda de Huellitas ---")
        println("1. Agregar paciente")
        println("2. Mostrar pacientes")
        println("3. Modificar paciente")
        println("4. Eliminar paciente")
        println("5. Salir")
        print("Elige una opción: ")
        opcion = readLine()!!.toInt()
        when (opcion) {
            1 -> {
                print("Nombre y especie: ")
                pacientes.add(readLine()!!)
                println("Paciente agregado a la agenda")
            }
            2 -> pacientes.forEachIndexed { indice, paciente -> println("$indice -> $paciente") }
            3 -> {
                print("Índice del paciente a modificar: ")
                val indice = readLine()!!.toInt()
                if (indice in pacientes.indices) {
                    print("Nuevo nombre y especie: ")
                    pacientes[indice] = readLine()!!
                    println("Ficha actualizada")
                } else println("Índice inválido")
            }
            4 -> {
                print("Índice del paciente a eliminar: ")
                val indice = readLine()!!.toInt()
                if (indice in pacientes.indices) println("Se eliminó ${pacientes.removeAt(indice)}")
                else println("Índice inválido")
            }
            5 -> println("Cerrando la agenda")
            else -> println("Opción no válida")
        }
    } while (opcion != 5)
}