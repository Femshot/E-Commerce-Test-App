package com.example.e_commerceapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.e_commerceapp.data.model.Product
import com.example.e_commerceapp.viewmodel.ProductViewModel

@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ProductViewModel = viewModel()
) {
    val product = viewModel.getProductById(productId)

    product?.let {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(it.name)
            Text(it.price.toString())
            Text(it.description)
        }
    } ?: Text("Product not Found")

}