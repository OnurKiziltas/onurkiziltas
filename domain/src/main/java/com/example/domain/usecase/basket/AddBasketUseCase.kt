package com.example.domain.usecase.basket

import com.example.domain.models.Product
import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository

class AddBasketUseCase(private val repository: BasketRepository) {
    suspend operator fun invoke(product: Product) {
        repository.addBasket(product)
    }
}