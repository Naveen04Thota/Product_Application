package com.example.productapp.network

import com.example.productapp.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts():List<Product>
}
