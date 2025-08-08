package com.example.domain.usecase.product

import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import com.example.domain.repositories.remote.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend fun invoke(): Flow<DataState<ProductResponse>>  {
        return repository.getAllProduct()
    }

    suspend fun invoke(productId : Int): Flow<DataState<Product>> {
        return repository.getProductById(productId)
    }
}