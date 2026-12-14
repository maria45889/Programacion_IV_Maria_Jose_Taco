package com.ute.techdash.ui.multimedia

data class PistaAudio(
    val id: Int,
    val titulo: String,
    val artista: String,
    val urlAudio: String,
    val urlPortada: String? = null,
    val duracion: Long = 0L
)
