package com.example.productapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productapp.model.Product
import com.example.productapp.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel:ViewModel(){

    private val repository = ProductRepository()

    var productList = mutableStateListOf<Product>()

    fun fetchProducts(){

        viewModelScope.launch {

            try{

                val result = repository.getProducts()
                productList.clear()
                productList.addAll(result)

            }catch (e:Exception){
                e.printStackTrace()
            }

        }
    }

    fun addProduct(product:Product){
        productList.add(product)
    }
}
