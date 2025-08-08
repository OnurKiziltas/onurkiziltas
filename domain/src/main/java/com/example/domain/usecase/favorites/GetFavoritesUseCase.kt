package com.example.domain.usecase.favorites

import com.example.domain.models.Product
import com.example.domain.repositories.local.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class GetFavoritesUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke() : Flow<List<Product>> {
        return repository.getAllFavorites()
    }
}