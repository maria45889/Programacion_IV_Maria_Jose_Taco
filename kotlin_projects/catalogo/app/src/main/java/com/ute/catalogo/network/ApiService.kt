package com.ute.catalogo.network

import com.ute.catalogo.model.PaginatedResponse
import com.ute.catalogo.model.ProductoApi
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductosApiService {
    @GET("products/")
    suspend fun obtenerProductos(
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 10,
        @Query("search") search: String? = null
    ): PaginatedResponse

    @GET("products/{id}/")
    suspend fun obtenerProducto(@Path("id") id: Int): ProductoApi
}
