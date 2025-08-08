package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.dao.entities.BasketEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BasketDao {
    @Query("SELECT * FROM basket")
    fun getAllBasket(): Flow<List<BasketEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBasket(favorite: BasketEntity)

    @Query("DELETE FROM basket WHERE id = :productId")
    suspend fun deleteBasketById(productId: Int)

    @Query("DELETE FROM basket")
    suspend fun removeAllBasket()

    @Query("UPDATE basket SET quantity = :newQuantity WHERE id = :productId")
    suspend fun updateQuantity(productId: Int, newQuantity: Int)

    @Query("SELECT quantity FROM basket WHERE id = :productId")
    suspend fun getQuantityById(productId: Int): Int
}