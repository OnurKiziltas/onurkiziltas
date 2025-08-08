package com.example.domain.usecase.basket

import com.example.domain.models.Product
import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository

class UpdateBasketUseCase(private val repository: BasketRepository) {
    suspend operator fun invoke(productId: Int,quantity : Int) {
        repository.updateBasket(productId,quantity)
    }
}