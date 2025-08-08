package com.example.domain.usecase.favorites

import com.example.domain.models.Product
import com.example.domain.repositories.local.FavoritesRepository

class AddFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(product: Product) {
        repository.addFavorite(product)
    }
}