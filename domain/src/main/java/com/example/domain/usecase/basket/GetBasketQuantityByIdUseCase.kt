package com.example.domain.usecase.basket

import com.example.domain.repositories.local.BasketRepository

class GetBasketQuantityByIdUseCase(private val repository: BasketRepository) {
    suspend operator fun invoke(productId : Int) : Int {
        return repository.getBasketQuantityById(productId)
    }
}