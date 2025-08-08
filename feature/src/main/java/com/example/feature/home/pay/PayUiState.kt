package com.example.feature.home.pay

import androidx.compose.runtime.Stable
import com.example.domain.models.Product
import com.example.domain.models.ProductResponse
import com.example.domain.models.SortOption
import com.example.feature.home.IViewState

@Stable
data class PayUiState(
    val isLoading: Boolean = false,
    val name: String? = null,
    val email: String? = null,
    val phone: String? = null
) : IViewState