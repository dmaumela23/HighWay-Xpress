package com.example.highwayxpress.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Product(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val price: Double,
    val imageUrl: String? = null
)