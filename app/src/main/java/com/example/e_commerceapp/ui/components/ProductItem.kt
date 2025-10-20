package com.example.e_commerceapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.e_commerceapp.data.model.Product

@Composable
fun ProductItem(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable( onClick = onClick )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(product.name, style = MaterialTheme.typography.titleMedium)
            Text(product.price.toString(), style = MaterialTheme.typography.bodyMedium)
        }
    }
}