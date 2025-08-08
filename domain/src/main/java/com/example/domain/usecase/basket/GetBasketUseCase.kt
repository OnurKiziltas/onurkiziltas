package com.example.domain.usecase.basket

import com.example.domain.models.Product
import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class GetBasketUseCase(private val repository: BasketRepository) {
    suspend operator fun invoke() : Flow<List<Product>> {
        return repository.getAllBasket()
    }
}