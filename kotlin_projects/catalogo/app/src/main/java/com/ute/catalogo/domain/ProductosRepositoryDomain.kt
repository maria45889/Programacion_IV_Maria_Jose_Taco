package com.ute.catalogo.domain

interface ProductosRepositoryDomain {
    suspend fun obtenerProductos(): Result<List<Producto>>
}
