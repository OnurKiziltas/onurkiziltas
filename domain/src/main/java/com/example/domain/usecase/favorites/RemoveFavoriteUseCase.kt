package com.example.domain.usecase.favorites

import com.example.domain.models.Product
import com.example.domain.repositories.local.FavoritesRepository

class RemoveFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(productId: Int) {
        repository.removeFavorite(productId)
    }
}