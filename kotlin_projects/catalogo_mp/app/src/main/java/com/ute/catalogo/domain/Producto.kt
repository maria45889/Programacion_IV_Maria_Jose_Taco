package com.ute.catalogo.domain

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val categoria: String,
    val stock: Int,
    val activo: Boolean
)
