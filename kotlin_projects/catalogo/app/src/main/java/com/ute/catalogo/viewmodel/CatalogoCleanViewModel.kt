package com.ute.catalogo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.domain.ObtenerProductosUseCase
import com.ute.catalogo.domain.Producto
import com.ute.catalogo.data.ProductosRepositoryAdapter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoCatalogoClean(val productos: List<Producto> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class CatalogoCleanViewModel(
    private val obtenerProductos: ObtenerProductosUseCase = ObtenerProductosUseCase(ProductosRepositoryAdapter())
) : ViewModel() {
    private val _estado = MutableStateFlow(EstadoCatalogoClean())
    val estado: StateFlow<EstadoCatalogoClean> = _estado.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _estado.value = _estado.value.copy(cargando = true, error = null)
            obtenerProductos().fold(
                onSuccess = { _estado.value = EstadoCatalogoClean(productos = it) },
                onFailure = { _estado.value = _estado.value.copy(cargando = false, error = it.message ?: "Error al cargar productos") }
            )
        }
    }

    init { cargar() }
}
