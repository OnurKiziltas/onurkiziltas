package com.example.feature.home.detail

import androidx.compose.runtime.Stable
import com.example.domain.models.Product
import com.example.feature.home.IViewState

@Stable
data class DetailUiState(
    val isLoading: Boolean = false,
    val data: Product ?= null,
    val isFavorite : Boolean = false
) : IViewState