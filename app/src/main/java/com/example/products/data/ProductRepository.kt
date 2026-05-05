package com.example.products.data

import com.example.products.model.Product

class ProductRepository {

    fun getProducts(): List<Product> {
        return listOf(
            Product(1, "Notebook", 3500.0),
            Product(2, "Mouse", 120.0),
            Product(3, "Teclado", 250.0),
            Product(4, "Monitor", 900.0),
            Product(5, "Headset", 399.0)
        )
    }
}