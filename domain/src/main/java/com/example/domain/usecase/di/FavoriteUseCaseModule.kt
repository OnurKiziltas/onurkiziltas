package com.example.domain.usecase.di

import com.example.domain.repositories.local.BasketRepository
import com.example.domain.repositories.local.FavoritesRepository
import com.example.domain.usecase.basket.GetBasketQuantityByIdUseCase
import com.example.domain.usecase.favorites.AddFavoriteUseCase
import com.example.domain.usecase.favorites.GetFavoritesUseCase
import com.example.domain.usecase.favorites.IsFavoriteUseCase
import com.example.domain.usecase.favorites.RemoveFavoriteUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
class FavoriteUseCaseModule {
    
    @Provides
    @ViewModelScoped
    fun provideAddFavoriteUseCase(repository: FavoritesRepository): AddFavoriteUseCase {
        return AddFavoriteUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideRemoveFavoriteUseCase(repository: FavoritesRepository): RemoveFavoriteUseCase {
        return RemoveFavoriteUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideGetFavoritesUseCase(repository: FavoritesRepository): GetFavoritesUseCase {
        return GetFavoritesUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideIsFavoriteUseCase(repository: FavoritesRepository): IsFavoriteUseCase {
        return IsFavoriteUseCase(repository)
    }

}