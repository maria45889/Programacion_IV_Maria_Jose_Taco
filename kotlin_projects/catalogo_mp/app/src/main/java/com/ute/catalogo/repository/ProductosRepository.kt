package com.ute.catalogo.repository

import com.ute.catalogo.model.PaginatedResponse
import com.ute.catalogo.model.ProductoApi
import com.ute.catalogo.network.ProductosApiService
import com.ute.catalogo.network.RetrofitClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ProductosRepository(private val api: ProductosApiService = RetrofitClient.productosApi) {
    private val cacheMutex = Mutex()
    private val cache = mutableMapOf<String, PaginatedResponse>()

    suspend fun obtenerProductos(page: Int = 1, pageSize: Int = 10, search: String? = null): Result<PaginatedResponse> =
        runCatching { api.obtenerProductos(page, pageSize, search) }

    suspend fun obtenerProducto(id: Int): Result<ProductoApi> =
        runCatching { api.obtenerProducto(id) }

    fun observarProductos(page: Int = 1, search: String? = null): Flow<Result<PaginatedResponse>> = flow {
        val clave = "$page:${search.orEmpty().trim().lowercase()}"
        val cacheado = cacheMutex.withLock { cache[clave] }
        cacheado?.let { emit(Result.success(it)) }

        val respuesta = obtenerProductos(page = page, search = search)
        respuesta.onSuccess { datos -> cacheMutex.withLock { cache[clave] = datos } }
        emit(respuesta)
    }
}
