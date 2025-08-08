package com.example.domain.usecase.basket

import com.example.domain.models.Product
import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository

class RemoveBasketUseCase(private val repository: BasketRepository) {
    suspend operator fun invoke(productId: Int) {
        repository.removeBasket(productId)
    }
}