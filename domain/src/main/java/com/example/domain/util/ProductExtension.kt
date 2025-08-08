package com.example.domain.util

import com.example.domain.models.ProductItemWithQuantity
import com.example.domain.models.Product
import java.util.Locale
import kotlin.math.round

fun Product.calculateDiscountedPrice(): String {
    val discountedPrice = this.price - (this.price * this.discountPercentage / 100)
    val formattedPriceString = String.format(Locale.US, "%.2f", discountedPrice)
    return formattedPriceString
}

fun ProductItemWithQuantity.calculateDiscountedPrice(): String {
    val discountedPrice = this.price - (this.price * this.discountPercentage / 100)
    val formattedPriceString = String.format(Locale.US, "%.2f", discountedPrice)
    return formattedPriceString
}

fun List<ProductItemWithQuantity>.calculateTotalPrice(): Double {
    return this.sumOf { it.price * it.quantity }
}

fun List<ProductItemWithQuantity>.calculateTotalDiscountAmount(): Double {
    val totalDiscountAmount = this.sumOf { product ->
        val originalPrice = product.price * product.quantity
        val discountedPrice = product.price - (product.price * product.discountPercentage / 100)
        (originalPrice - discountedPrice * product.quantity)
    }

    return round(totalDiscountAmount * 100) / 100
}

fun List<ProductItemWithQuantity>.calculateTotalDiscountedPrice(): Double {
    val totalDiscountedPrice = this.sumOf { product ->
        val discountedPricePerItem = product.price - (product.price * product.discountPercentage / 100)
        discountedPricePerItem * product.quantity
    }

    return round(totalDiscountedPrice * 100) / 100
}

fun Product.ellipsize(): String {
    val maxLength = 30
    if (this.description.length <= maxLength) {
        return this.description
    }
    return this.description.substring(0, maxLength) + "..."
}