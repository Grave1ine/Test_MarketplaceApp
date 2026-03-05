package com.example.core_network

import retrofit2.http.GET

data class ProductDto(
    val id: String,
    val model: String,
    val description: String,
    val features: String,
    val categories: List<String>,
    val imageUrl: String,
    val price: Int,
    val editedAt: Long,
)

interface ProductsApi {
    @GET("products")
    suspend fun getProducts(): List<ProductDto>
}