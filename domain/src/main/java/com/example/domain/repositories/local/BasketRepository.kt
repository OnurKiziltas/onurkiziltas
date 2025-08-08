package com.example.domain.repositories.local

import com.example.domain.models.Product
import kotlinx.coroutines.flow.Flow

interface BasketRepository {

    fun getAllBasket(): Flow<List<Product>>
    suspend fun addBasket(product: Product)
    suspend fun removeBasket(productId: Int)
    suspend fun removeAllBasket()
    suspend fun updateBasket(productId: Int,quantity : Int)
    suspend fun getBasketQuantityById(productId: Int): Int

}