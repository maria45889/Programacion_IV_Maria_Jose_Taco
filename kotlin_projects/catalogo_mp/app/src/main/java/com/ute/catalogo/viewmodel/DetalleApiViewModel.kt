package com.ute.catalogo.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.ProductoApi
import com.ute.catalogo.repository.ProductosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoDetalleApi(val producto: ProductoApi? = null, val cargando: Boolean = true, val error: String? = null)

class DetalleApiViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val repositorio = ProductosRepository()
    private val _estado = MutableStateFlow(EstadoDetalleApi())
    val estado: StateFlow<EstadoDetalleApi> = _estado.asStateFlow()
    private val productoId: Int = checkNotNull(savedStateHandle["id"])

    init {
        viewModelScope.launch {
            repositorio.obtenerProducto(productoId).fold(
                onSuccess = { _estado.value = EstadoDetalleApi(producto = it, cargando = false) },
                onFailure = { _estado.value = EstadoDetalleApi(cargando = false, error = it.message ?: "No se pudo cargar el producto") }
            )
        }
    }
}
