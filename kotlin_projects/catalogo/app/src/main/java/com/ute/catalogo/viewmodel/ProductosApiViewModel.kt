package com.ute.catalogo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.ProductoApi
import com.ute.catalogo.repository.ProductosRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EstadoProductosApi(
    val productos: List<ProductoApi> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val busqueda: String = "",
    val pagina: Int = 1,
    val total: Int = 0
)

class ProductosApiViewModel(
    private val repositorio: ProductosRepository = ProductosRepository()
) : ViewModel() {
    private val _estado = MutableStateFlow(EstadoProductosApi())
    val estado: StateFlow<EstadoProductosApi> = _estado.asStateFlow()
    private val consultas = MutableStateFlow("")
    private var cargaActual: Job? = null

    init {
        viewModelScope.launch {
            consultas.debounce(500).distinctUntilChanged().collectLatest { consulta ->
                cargar(consulta, pagina = 1)
            }
        }
    }

    fun actualizarQuery(query: String) {
        _estado.update { it.copy(busqueda = query) }
        consultas.value = query
    }

    fun recargar() {
        cargaActual?.cancel()
        cargaActual = viewModelScope.launch { cargar(_estado.value.busqueda, _estado.value.pagina) }
    }

    fun cargarSiguientePagina() {
        val siguiente = _estado.value.pagina + 1
        if (_estado.value.productos.size < _estado.value.total) {
            cargaActual?.cancel()
            cargaActual = viewModelScope.launch { cargar(_estado.value.busqueda, siguiente, append = true) }
        }
    }

    private suspend fun cargar(query: String, pagina: Int, append: Boolean = false) {
        _estado.update { it.copy(cargando = true, error = null) }
        repositorio.observarProductos(pagina, query.ifBlank { null }).collect { resultado ->
            resultado.fold(
                onSuccess = { respuesta ->
                    _estado.update { previo ->
                        previo.copy(
                            productos = if (append) (previo.productos + respuesta.results).distinctBy { it.id } else respuesta.results,
                            cargando = false,
                            error = null,
                            busqueda = query,
                            pagina = pagina,
                            total = respuesta.count
                        )
                    }
                },
                onFailure = { error ->
                    _estado.update {
                        it.copy(
                            cargando = false,
                            error = error.message ?: "No se pudo cargar el catálogo"
                        )
                    }
                }
            )
        }
    }
}
