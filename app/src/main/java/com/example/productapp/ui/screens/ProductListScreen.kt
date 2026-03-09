package com.example.productapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.productapp.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(navController:NavController, viewModel:ProductViewModel){

    LaunchedEffect(Unit){
        viewModel.fetchProducts()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)){

        Button(onClick={ navController.navigate("add") }){
            Text("Add Product")
        }

        LazyColumn{

            items(viewModel.productList){product->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {

                            navController.navigate(
                                "detail/${product.title}/${product.price}/${product.description}"
                            )

                        }
                ){

                    Column(modifier=Modifier.padding(16.dp)){

                        Text(product.title)
                        Text("₹${product.price}")

                    }

                }

            }

        }

    }

}
