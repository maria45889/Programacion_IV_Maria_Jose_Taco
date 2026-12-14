package com.ute.techdash.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TareasDao {
    @Query("SELECT * FROM tareas ORDER BY prioridad DESC, creadaEn DESC")
    fun observarTodas(): Flow<List<TareaEntity>>

    @Query("SELECT tareas.* FROM tareas JOIN tareas_fts ON tareas.id = tareas_fts.rowid WHERE tareas_fts MATCH :consulta")
    suspend fun buscarFts(consulta: String): List<TareaEntity>

    @Query("SELECT * FROM tareas WHERE titulo LIKE '%' || :consulta || '%' OR descripcion LIKE '%' || :consulta || '%'")
    suspend fun buscarLike(consulta: String): List<TareaEntity>

    @Insert
    suspend fun insertar(tarea: TareaEntity)

    @Update
    suspend fun actualizar(tarea: TareaEntity)

    @Delete
    suspend fun eliminar(tarea: TareaEntity)

    @Query("DELETE FROM tareas WHERE completada = 1")
    suspend fun eliminarCompletadas()
}
