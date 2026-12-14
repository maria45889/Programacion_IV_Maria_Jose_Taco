package com.ute.catalogo.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Producto_mp
import com.ute.catalogo.model.productosDeMuestra_mp
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// sealed class en el mismo archivo del ViewModel — alternativa: archivo propio
sealed class UiState_mp<out T> {
    object Loading                        : UiState_mp<Nothing>()
    data class Success<T>(val data: T)    : UiState_mp<T>()
    data class Error(val message: String) : UiState_mp<Nothing>()
}

class ProductosViewModelTacoPaso2_mp : ViewModel() {

    // Un solo StateFlow con todos los estados posibles
    private val _uiState = MutableStateFlow<UiState_mp<List<Producto_mp>>>(UiState_mp.Loading)
    val uiState: StateFlow<UiState_mp<List<Producto_mp>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private var todosLosProductos: List<Producto_mp> = emptyList()

    init { cargarProductos() }

    fun cargarProductos(simularError: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = UiState_mp.Loading
            delay(800)

            if (simularError) {
                // En el Paso 5 esto vendrá de una excepción real de Retrofit
                _uiState.value = UiState_mp.Error("Error de conexión (simulado)")
                return@launch
            }

            try {
                todosLosProductos = productosDeMuestra_mp
                _uiState.value = UiState_mp.Success(todosLosProductos)
            } catch (e: Exception) {
                _uiState.value = UiState_mp.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        val actual = _uiState.value
        if (actual is UiState_mp.Success) {
            _uiState.value = UiState_mp.Success(
                if (query.isBlank()) todosLosProductos
                else todosLosProductos.filter {
                    it.nombre.contains(query, ignoreCase = true) ||
                            it.categoria.contains(query, ignoreCase = true)
                }
            )
        }
    }

    fun recargar() { cargarProductos() }
}
