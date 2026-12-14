package com.ute.catalogo.model

// Producto veterinario local — usado en los pasos 1 al 4
data class Producto_mp(
    val id:        Int,
    val nombre:    String,
    val precio:    Double,
    val categoria: String,
    val stock:     Int,
    val activo:    Boolean = true
)

// Producto veterinario de la API — mapea el JSON de los pasos 5 y 6
data class ProductoApi_mp(
    val id:            Int,
    val name:          String,
    val slug:          String,
    val price:         String,
    val stock:         Int,
    val is_active:     Boolean,
    val url_image:     String,
    val category_name: String
)

data class PaginatedResponse_mp(
    val count:    Int,
    val next:     String?,
    val previous: String?,
    val results:  List<ProductoApi_mp>
)

// Datos locales de muestra — Clínica Veterinaria Huellitas
val productosDeMuestra_mp = listOf(
    Producto_mp(1, "Royal Canin Adulto 3 kg",   32.50, "Alimentos",    10),
    Producto_mp(2, "Whiskas Sobre Atún 85 g",    8.75, "Alimentos",    20),
    Producto_mp(3, "Pipeta Antipulgas Bravecto", 12.00, "Medicamentos", 15, activo = false),
    Producto_mp(4, "Shampoo Hipoalergénico",     9.50, "Higiene",      18),
    Producto_mp(5, "Collar Antipulgas Seresto", 15.00, "Accesorios",    6),
    Producto_mp(6, "Arena Sanitaria Cat's Best", 6.25, "Higiene",      25),
    Producto_mp(7, "Suplemento Cachorros",      10.50, "Medicamentos", 12),
    Producto_mp(8, "Correa Reflectante 1.5 m",  13.00, "Accesorios",    9),
)
