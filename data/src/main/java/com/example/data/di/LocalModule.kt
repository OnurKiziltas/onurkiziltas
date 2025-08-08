package com.example.data.di

import android.content.Context
import androidx.room.Room
import com.example.data.dao.BasketDao
import com.example.data.dao.FavoritesDao
import com.example.data.local.AppDatabase
import com.example.data.repositories.local.BasketRepositoryImpl
import com.example.data.repositories.local.FavoritesRepositoryImpl
import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_db" // Veritabanı adı
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideFavoritesDao(appDatabase: AppDatabase): FavoritesDao {
        return appDatabase.favoritesDao()
    }

    @Provides
    @Singleton
    fun provideBasketDao(appDatabase: AppDatabase): BasketDao {
        return appDatabase.basketDao()
    }

    @Provides
    @Singleton
    fun provideFavoriteRepository(favoriteDao: FavoritesDao): FavoritesRepository {
        return FavoritesRepositoryImpl(favoriteDao)

    }

    @Provides
    @Singleton
    fun provideBasketRepository(basketDao: BasketDao): BasketRepository {
        return BasketRepositoryImpl(basketDao)

    }


}