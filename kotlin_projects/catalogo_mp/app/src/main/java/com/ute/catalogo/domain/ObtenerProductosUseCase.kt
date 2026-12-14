package com.ute.catalogo.domain

class ObtenerProductosUseCase(private val repositorio: ProductosRepositoryDomain) {
    suspend operator fun invoke(): Result<List<Producto>> = repositorio.obtenerProductos()
}
