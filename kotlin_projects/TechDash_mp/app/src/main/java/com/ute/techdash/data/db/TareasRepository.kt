package com.ute.techdash.data.db

import kotlinx.coroutines.flow.Flow

class TareasRepository(private val dao: TareasDao) {
    val tareas: Flow<List<TareaEntity>> = dao.observarTodas()

    suspend fun agregar(titulo: String, prioridad: Int, etiqueta: String) {
        dao.insertar(
            TareaEntity(titulo = titulo.trim(), prioridad = prioridad, etiqueta = etiqueta.trim())
        )
    }

    suspend fun actualizar(tarea: TareaEntity) = dao.actualizar(tarea)

    suspend fun eliminar(tarea: TareaEntity) = dao.eliminar(tarea)

    suspend fun restaurar(tarea: TareaEntity) = dao.insertar(tarea)

    suspend fun eliminarCompletadas() = dao.eliminarCompletadas()
}
