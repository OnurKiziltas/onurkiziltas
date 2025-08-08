package com.example.data.repositories.remote

import com.example.data.api.ApiService
import com.example.data.api.BaseRepositoryImpl
import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import com.example.domain.repositories.remote.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): BaseRepositoryImpl(), ProductRepository {

    override suspend fun getAllProduct() : Flow<DataState<ProductResponse>> = getResult {
        apiService.getAllProduct()
    }
    override suspend fun getProductById(productId: Int) : Flow<DataState<Product>> = getResult {
        apiService.getProductById(productId)
    }
}