package com.ute.componentes.models

data class Contacto_mp(
    val id:       Int,
    val nombre:   String,
    val email:    String,
    val telefono: String,
    val mascota:  String = "",
    val favorito: Boolean = false
)

// Lista de muestra — tutores y mascotas de Clínica Veterinaria Huellitas
val contactosDeMuestra_mp = listOf(
    Contacto_mp(1, "Ana García",    "ana@huellitas.vet",    "+593 99 111 2222", "Luna (Perro)",   favorito = true),
    Contacto_mp(2, "Luis Martínez", "luis@huellitas.vet",   "+593 99 333 4444", "Michi (Gato)"),
    Contacto_mp(3, "María López",   "maria@huellitas.vet",  "+593 99 555 6666", "Rocky (Perro)",  favorito = true),
    Contacto_mp(4, "Carlos Ruiz",   "carlos@huellitas.vet", "+593 99 777 8888", "Nala (Gato)"),
    Contacto_mp(5, "Sofía Torres",  "sofia@huellitas.vet",  "+593 99 999 0000", "Toby (Perro)"),
    Contacto_mp(6, "Pedro Mora",    "pedro@huellitas.vet",  "+593 98 111 2222", "Kiwi (Ave)"),
    Contacto_mp(7, "Elena Vega",    "elena@huellitas.vet",  "+593 98 333 4444", "Max (Perro)",    favorito = true),
    Contacto_mp(8, "Diego Paz",     "diego@huellitas.vet",  "+593 98 555 6666", "Simba (Gato)"),
)
