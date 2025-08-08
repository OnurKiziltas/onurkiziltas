package com.example.data.api

import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("product")
    suspend fun getAllProduct(): Response<ProductResponse>

    @GET("product/{productId}")
    suspend fun getProductById(
        @Path("productId") productId: Int,
    ) : Response<Product>
}