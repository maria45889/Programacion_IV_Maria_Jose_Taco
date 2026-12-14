package com.ute.techdash.data.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Fts4

@Entity(tableName = "tareas_fts")
@Fts4(contentEntity = TareaEntity::class)
data class TareaFts(
    @ColumnInfo(name = "titulo") val titulo: String,
    @ColumnInfo(name = "descripcion") val descripcion: String
)
