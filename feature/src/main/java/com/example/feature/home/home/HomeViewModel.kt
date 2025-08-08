package com.example.feature.home.home

import androidx.lifecycle.viewModelScope
import com.example.domain.models.CategoryOption
import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.models.SortOption
import com.example.domain.usecase.product.ProductUseCase
import com.example.feature.home.IViewEvent
import com.example.feature.home.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCase: ProductUseCase,
) : BaseViewModel<HomeUiState, HomeUiEvent>() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private var originalProducts: List<Product> = emptyList()

    private val categoryList : List<String> = listOf(
        CategoryOption.BEAUTY.value,
        CategoryOption.LAPTOPS.value,
        CategoryOption.FRAGRANCES.value
    )

    init {
        getAllProduct()
    }

    private fun getAllProduct() {
        viewModelScope.launch {
            setState { currentState.copy(isLoading = true) }
            useCase.invoke().collect() {
                when (it) {
                    is DataState.Error -> {
                        setState { currentState.copy(isLoading = false) }
                        setEvent(HomeUiEvent.SnackBarError(it.apiError?.message))
                    }

                    is DataState.Loading -> {
                        setState { currentState.copy(isLoading = true) }
                    }

                    is DataState.Success -> {
                        setState { currentState.copy(data = it.data.products, isLoading = false, categories = categoryList) }
                        originalProducts = it.data.products
                    }

                }
            }

        }
    }

    fun onCategorySelected(category: String?) {
        val newSelectedCategory =
            if (currentState.selectedCategory == category) null else category
        setState { currentState.copy(selectedCategory = newSelectedCategory) }
        applyFiltersAndSorting()
    }

    fun onSortOptionSelected(sortOption: SortOption) {
        setState { currentState.copy(sortOption = sortOption) }
        applyFiltersAndSorting()
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        applyFiltersAndSorting()
    }

    private fun applyFiltersAndSorting() {
            val filteredProducts = currentState.selectedCategory?.let { category ->
                originalProducts.filter { it.category == category }
            } ?: originalProducts

            val filteredAndSearchedProducts = if (_searchQuery.value.isNotBlank()) {
                filteredProducts.filter { product ->
                    product.title.contains(_searchQuery.value, ignoreCase = true) ||
                            product.description.contains(_searchQuery.value, ignoreCase = true)
                }
            } else {
                filteredProducts
            }

            val finalDisplayList = when (currentState.sortOption) {
                SortOption.PRICE_LOW_TO_HIGH -> filteredAndSearchedProducts.sortedBy { it.price }
                SortOption.PRICE_HIGH_TO_LOW -> filteredAndSearchedProducts.sortedByDescending { it.price }
                SortOption.ALPHABETICAL_ASCENDING -> filteredAndSearchedProducts.sortedBy { it.title }
                SortOption.ALPHABETICAL_DESCENDING -> filteredAndSearchedProducts.sortedByDescending { it.title }
                else -> filteredAndSearchedProducts
            }

            setState { currentState.copy(data = finalDisplayList) }
    }

    fun showBottomSheetShort() {
        setState { currentState.copy(isShortBottomSheetVisible = true) }
    }

    fun dismissBottomSheetShort() {
        setState { currentState.copy(isShortBottomSheetVisible = false) }
    }

    fun showBottomSheetFilter() {
        setState { currentState.copy(isFilterBottomSheetVisible = true) }
    }

    fun dismissBottomSheetFilter() {
        setState { currentState.copy(isFilterBottomSheetVisible = false) }
    }

    override fun onTriggerEvent(event: HomeUiEvent) {}
    override fun createInitialState() = HomeUiState()


}

sealed class HomeUiEvent : IViewEvent {
    class SnackBarError(val message: String?) : HomeUiEvent()
}

