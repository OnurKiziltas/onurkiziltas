package com.example.domain.models

data class ProductItemWithQuantity(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val discountPercentage: Double,
    val images: String?,
    val quantity : Int
)
