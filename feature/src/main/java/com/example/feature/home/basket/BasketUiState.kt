package com.example.feature.home.basket

import androidx.compose.runtime.Stable
import com.example.domain.models.Product
import com.example.feature.home.IViewState

@Stable
data class BasketUiState(
    val isLoading: Boolean = false,
    val data: Product ?= null,
    val isBasket : Boolean = false
) : IViewState