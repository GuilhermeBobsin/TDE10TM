package com.example.products.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.products.data.ProductRepository
import com.example.products.model.Product

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()

    val products: LiveData<List<Product>> = _products

    fun loadProducts() {
        _products.value = repository.getProducts()
    }
}