package com.example.data.repositories.local

import com.example.data.api.BaseRepositoryImpl
import com.example.data.dao.BasketDao
import com.example.data.dao.entities.toBasketEntity
import com.example.data.dao.entities.toProduct
import com.example.domain.models.Product
import com.example.domain.repositories.local.BasketRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BasketRepositoryImpl @Inject constructor(
    private val basketDao : BasketDao
) : BaseRepositoryImpl(), BasketRepository {

    override fun getAllBasket(): Flow<List<Product>> {
        return basketDao.getAllBasket().map { entities ->
            entities.map { it.toProduct() }
        }
    }

    override suspend fun addBasket(product: Product) {
        val basketEntity = product.toBasketEntity()
        basketDao.insertBasket(basketEntity)
    }

    override suspend fun removeBasket(productId: Int) {
        basketDao.deleteBasketById(productId)
    }

    override suspend fun removeAllBasket() {
        basketDao.removeAllBasket()
    }

    override suspend fun updateBasket(productId: Int,quantity : Int) {
        basketDao.updateQuantity(productId,quantity)
    }

    override suspend fun getBasketQuantityById(productId: Int): Int {
        return basketDao.getQuantityById(productId)
    }


}