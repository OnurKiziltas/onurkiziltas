package com.example.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.data.dao.BasketDao
import com.example.data.dao.FavoritesDao
import com.example.data.dao.entities.BasketEntity
import com.example.data.dao.entities.FavoritesEntity

@Database(entities = [FavoritesEntity::class,BasketEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoritesDao(): FavoritesDao
    abstract fun basketDao(): BasketDao
}