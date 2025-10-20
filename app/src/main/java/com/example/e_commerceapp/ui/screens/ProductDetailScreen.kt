package com.example.e_commerceapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.e_commerceapp.viewmodel.ProductViewModel

@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ProductViewModel = viewModel()
) {
    val product = viewModel.getProductById(productId)
    val context = LocalContext.current.applicationContext

    product?.let {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(it.name)
            Text(it.price.toString())
            Text(it.description)
            Toast.makeText(
                context,
                "Showing ${product.name} information",
                Toast.LENGTH_SHORT
            ).show()
        }
    } ?: Text("Product not Found")

}