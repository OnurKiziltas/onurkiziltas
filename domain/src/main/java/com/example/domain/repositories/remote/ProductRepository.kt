package com.example.domain.repositories.remote

import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getAllProduct(): Flow<DataState<ProductResponse>>
    suspend fun getProductById(productId : Int): Flow<DataState<Product>>
}