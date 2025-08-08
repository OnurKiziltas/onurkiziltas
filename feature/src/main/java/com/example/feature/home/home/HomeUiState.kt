package com.example.feature.home.home

import androidx.compose.runtime.Stable
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import com.example.domain.models.SortOption
import com.example.feature.home.IViewState

@Stable
data class HomeUiState(
    val isLoading: Boolean = false,
    val data: List<Product>? = null,
    val categories : List<String> = emptyList(),
    val selectedCategory: String? = null,
    val sortOption: SortOption = SortOption.DEFAULT,
    val isShortBottomSheetVisible: Boolean = false,
    val isFilterBottomSheetVisible: Boolean = false
) : IViewState