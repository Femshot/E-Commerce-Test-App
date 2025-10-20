package com.example.e_commerceapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.e_commerceapp.data.model.Product

class ProductViewModel: ViewModel() {
    val productList = listOf(
        Product(1, "Wireless Headphone", 5000.00, "High Quality Sound & Zero Noise Cancellation"),
        Product(2, "Laptop", 14000.00, "A sleek, beautiful windows laptop"),
        Product(3, "Bluetooth Speaker", 7500.00, "Portable & waterproof, stereo speaker")
    )

    fun getProductById(id: Int): Product? {
        return productList.find { it.id == id }
    }
}