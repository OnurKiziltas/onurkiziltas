package com.example.data.repositories.local

import com.example.data.api.BaseRepositoryImpl
import com.example.data.dao.FavoritesDao
import com.example.data.dao.entities.toFavoritesEntity
import com.example.data.dao.entities.toProduct
import com.example.domain.models.Product
import com.example.domain.repositories.local.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class FavoritesRepositoryImpl @Inject constructor(
    private val favoritesDao: FavoritesDao
) : BaseRepositoryImpl(), FavoritesRepository {

    override fun getAllFavorites(): Flow<List<Product>> {
        return favoritesDao.getAllFavorites().map { entities ->
            entities.map { it.toProduct() }
        }
    }

    override suspend fun addFavorite(product: Product) {
        val favoriteEntity = product.toFavoritesEntity()
        favoritesDao.insertFavorite(favoriteEntity)
    }

    override suspend fun removeFavorite(productId: Int) {
        favoritesDao.deleteFavoriteById(productId)
    }

    override suspend fun isFavorite(productId: Int): Boolean {
        return favoritesDao.isFavorite(productId)
    }

}