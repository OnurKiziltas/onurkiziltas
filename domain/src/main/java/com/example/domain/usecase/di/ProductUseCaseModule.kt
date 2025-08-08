package com.example.domain.usecase.di

import com.example.domain.repositories.remote.ProductRepository
import com.example.domain.usecase.product.ProductUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
class ProductUseCaseModule {

    @ViewModelScoped
    @Provides
    fun provideChapterUseCase(repository: ProductRepository): ProductUseCase {
        return ProductUseCase(repository)
    }

}