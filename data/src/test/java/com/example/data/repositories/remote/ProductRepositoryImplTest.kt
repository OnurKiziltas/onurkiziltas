package com.example.data.repositories.remote

import com.example.data.api.ApiService
import com.example.domain.models.DataState
import com.example.domain.models.Dimensions
import com.example.domain.models.Meta
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import retrofit2.Response
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class ProductRepositoryImplTest {

    @MockK
    private lateinit var apiService: ApiService

    private lateinit var repository: ProductRepositoryImpl

    @Before
    fun setUp() {

        MockKAnnotations.init(this)
        repository = ProductRepositoryImpl(apiService)
    }

    @Test
    fun `getAllProduct returns success data on successful API response`() = runTest {
        val expectedProductResponse = ProductResponse(
            products = listOf(Product(id = 1,
                title = "title",
                description = "description",
                category = "",
                price = 10.12,
                discountPercentage = 12.00,
                rating = 0.0,
                stock = 12,
                tags = emptyList(),
                brand = "",
                sku = "",
                weight = 0,
                dimensions = Dimensions(0.0, 0.0, 0.0),
                warrantyInformation = "",
                shippingInformation = "",
                availabilityStatus = "",
                reviews = emptyList(),
                returnPolicy = "",
                minimumOrderQuantity = 0,
                meta = Meta("", "","",""),
                images = listOf(""),
                thumbnail = ""))
        )

        coEvery { apiService.getAllProduct() } returns Response.success(expectedProductResponse)

        val flow = repository.getAllProduct()
        val firstState = flow.first()
        assertTrue(firstState is DataState.Loading)

        val successState = flow.first { it is DataState.Success } as DataState.Success
        assertEquals(expectedProductResponse, successState.data)
    }

    @Test
    fun `getAllProduct returns error state on API failure`() = runTest {
        val errorMessage = "Network Error"
        coEvery { apiService.getAllProduct() } throws IOException(errorMessage)
        val flow = repository.getAllProduct()

        val firstState = flow.first()
        assertTrue(firstState is DataState.Loading)

        val errorState = flow.first { it is DataState.Error } as DataState.Error
        assertEquals(errorMessage, errorState.apiError?.message)
    }

    @Test
    fun `getProductById returns success data on successful API response`() = runTest {
        val productId = 1
        val expectedProduct = Product(id = 1,
            title = "title",
            description = "description",
            category = "",
            price = 10.12,
            discountPercentage = 12.00,
            rating = 0.0,
            stock = 12,
            tags = emptyList(),
            brand = "",
            sku = "",
            weight = 0,
            dimensions = Dimensions(0.0, 0.0, 0.0),
            warrantyInformation = "",
            shippingInformation = "",
            availabilityStatus = "",
            reviews = emptyList(),
            returnPolicy = "",
            minimumOrderQuantity = 0,
            meta = Meta("", "","",""),
            images = listOf(""),
            thumbnail = "")

        coEvery { apiService.getProductById(productId) } returns Response.success(expectedProduct)

        val flow = repository.getProductById(productId)

        val successState = flow.first { it is DataState.Success } as DataState.Success
        assertEquals(expectedProduct, successState.data)
    }

    @Test
    fun `getProductById returns error state on API failure`() = runTest {
        val productId = 1
        val errorMessage = "Product Not Found"
        coEvery { apiService.getProductById(productId) } throws IOException(errorMessage)

        val flow = repository.getProductById(productId)

        val errorState = flow.first { it is DataState.Error } as DataState.Error
        assertEquals(errorMessage, errorState.apiError?.message)
    }
}