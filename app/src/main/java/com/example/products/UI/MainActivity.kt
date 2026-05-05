package com.example.products.UI


import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.products.viewmodel.ProductViewModel
import ProductAdapter
import androidx.activity.R


class MainActivity : AppCompatActivity() {

    private val viewModel: ProductViewModel by viewModels()

    private val productAdapter = ProductAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        setupRecyclerView()
        observeProducts()

        viewModel.loadProducts()
    }

    private fun setupRecyclerView() {
        val recyclerProducts = findViewById<RecyclerView>(R.id.recyclerProducts)

        recyclerProducts.layoutManager = LinearLayoutManager(this)

        recyclerProducts.adapter = productAdapter
    }

    private fun observeProducts() {
        viewModel.products.observe(this) { products ->
            productAdapter.submitList(products)
        }
    }
}