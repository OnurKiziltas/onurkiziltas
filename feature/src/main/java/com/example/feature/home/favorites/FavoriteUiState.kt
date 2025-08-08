package com.example.feature.home.favorites

import androidx.compose.runtime.Stable
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import com.example.feature.home.IViewState

@Stable
data class FavoriteUiState(
    val isLoading: Boolean = false,
    val favorites: List<Product>? = null,
) : IViewState