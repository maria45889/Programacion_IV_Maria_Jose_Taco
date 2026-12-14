package com.ute.catalogo.data

import com.ute.catalogo.domain.Producto
import com.ute.catalogo.domain.ProductosRepositoryDomain
import com.ute.catalogo.network.ProductosApiService
import com.ute.catalogo.network.RetrofitClient

class ProductosRepositoryAdapter(
    private val api: ProductosApiService = RetrofitClient.productosApi
) : ProductosRepositoryDomain {
    override suspend fun obtenerProductos(): Result<List<Producto>> = runCatching {
        api.obtenerProductos().results.map { dto ->
            Producto(
                id = dto.id,
                nombre = dto.name,
                precio = dto.price.toDouble(),
                categoria = dto.category_name,
                stock = dto.stock,
                activo = dto.is_active
            )
        }
    }
}
