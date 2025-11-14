package com.example.highwayxpress.repository

import com.example.highwayxpress.data.remote.ApiService
import com.example.highwayxpress.model.Product
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun fetchProducts(): List<Product> = api.getProducts()
}