package com.example.domain.usecase.di

import com.example.domain.repositories.local.BasketRepository
import com.example.domain.usecase.basket.AddBasketUseCase
import com.example.domain.usecase.basket.GetBasketQuantityByIdUseCase
import com.example.domain.usecase.basket.GetBasketUseCase
import com.example.domain.usecase.basket.RemoveAllBasketUseCase
import com.example.domain.usecase.basket.RemoveBasketUseCase
import com.example.domain.usecase.basket.UpdateBasketUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
class BasketUseCaseModule {
    
    @Provides
    @ViewModelScoped
    fun provideAddBasketUseCase(repository: BasketRepository): AddBasketUseCase {
        return AddBasketUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideRemoveBasketUseCase(repository: BasketRepository): RemoveBasketUseCase {
        return RemoveBasketUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideGetBasketsUseCase(repository: BasketRepository): GetBasketUseCase {
        return GetBasketUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideUpdateBasketUseCase(repository: BasketRepository): UpdateBasketUseCase {
        return UpdateBasketUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideGetBasketItemByIdUseCase(repository: BasketRepository): GetBasketQuantityByIdUseCase {
        return GetBasketQuantityByIdUseCase(repository)
    }

    @Provides
    @ViewModelScoped
    fun provideRemoveAllBasketUseCase(repository: BasketRepository): RemoveAllBasketUseCase {
        return RemoveAllBasketUseCase(repository)
    }

}