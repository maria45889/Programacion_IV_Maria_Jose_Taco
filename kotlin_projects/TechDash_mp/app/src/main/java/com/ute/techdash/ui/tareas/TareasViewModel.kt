package com.ute.techdash.ui.tareas

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.data.db.AppDatabase
import com.ute.techdash.data.db.TareaEntity
import com.ute.techdash.data.db.TareasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class FiltroTareas { TODAS, PENDIENTES, COMPLETADAS }

data class TareasUiState(
    val tareas: List<TareaEntity> = emptyList(),
    val busqueda: String = "",
    val filtro: FiltroTareas = FiltroTareas.TODAS
) {
    val pendientes: Int get() = tareas.count { !it.completada }
}

class TareasViewModel(private val repositorio: TareasRepository) : ViewModel() {
    private val busqueda = MutableStateFlow("")
    private val filtro = MutableStateFlow(FiltroTareas.TODAS)

    val uiState = combine(repositorio.tareas, busqueda, filtro) { tareas, texto, filtroActual ->
        val filtradas = tareas.filter { tarea ->
            val coincideTexto = tarea.titulo.contains(texto, ignoreCase = true) ||
                tarea.descripcion.contains(texto, ignoreCase = true) ||
                tarea.etiqueta.contains(texto, ignoreCase = true)
            val coincideFiltro = when (filtroActual) {
                FiltroTareas.TODAS -> true
                FiltroTareas.PENDIENTES -> !tarea.completada
                FiltroTareas.COMPLETADAS -> tarea.completada
            }
            coincideTexto && coincideFiltro
        }
        TareasUiState(filtradas, texto, filtroActual)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TareasUiState())

    fun setBusqueda(texto: String) {
        busqueda.value = texto
    }

    fun setFiltro(nuevoFiltro: FiltroTareas) {
        filtro.value = nuevoFiltro
    }

    fun agregar(titulo: String, prioridad: Int, etiqueta: String) {
        viewModelScope.launch { repositorio.agregar(titulo, prioridad, etiqueta) }
    }

    fun toggleCompletada(tarea: TareaEntity) {
        viewModelScope.launch { repositorio.actualizar(tarea.copy(completada = !tarea.completada)) }
    }

    fun eliminar(tarea: TareaEntity) {
        viewModelScope.launch { repositorio.eliminar(tarea) }
    }

    fun restaurar(tarea: TareaEntity) {
        viewModelScope.launch { repositorio.restaurar(tarea) }
    }

    fun eliminarCompletadas() {
        viewModelScope.launch { repositorio.eliminarCompletadas() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val dao = AppDatabase.obtener(context).tareasDao()
                    return TareasViewModel(TareasRepository(dao)) as T
                }
            }
    }
}
