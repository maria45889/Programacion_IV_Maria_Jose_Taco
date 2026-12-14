package com.ute.techdash.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class TareaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val descripcion: String = "",
    val completada: Boolean = false,
    val prioridad: Int = 1,
    val creadaEn: Long = System.currentTimeMillis(),
    val etiqueta: String = "",
    val fechaVencimiento: Long? = null
)
