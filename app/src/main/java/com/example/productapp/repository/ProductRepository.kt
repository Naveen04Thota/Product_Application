package com.example.productapp.repository

import com.example.productapp.network.RetrofitInstance

class ProductRepository {

    suspend fun getProducts() =
        RetrofitInstance.api.getProducts()
}
