package com.example.domain.repositories.local

import com.example.domain.models.Product
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {

    fun getAllFavorites(): Flow<List<Product>>
    suspend fun addFavorite(product: Product)
    suspend fun removeFavorite(productId: Int)
    suspend fun isFavorite(productId: Int): Boolean

}