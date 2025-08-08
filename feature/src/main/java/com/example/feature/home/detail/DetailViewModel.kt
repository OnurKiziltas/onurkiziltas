package com.example.feature.home.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.usecase.basket.AddBasketUseCase
import com.example.domain.usecase.basket.GetBasketQuantityByIdUseCase
import com.example.domain.usecase.basket.RemoveBasketUseCase
import com.example.domain.usecase.basket.UpdateBasketUseCase
import com.example.domain.usecase.favorites.AddFavoriteUseCase
import com.example.domain.usecase.favorites.IsFavoriteUseCase
import com.example.domain.usecase.favorites.RemoveFavoriteUseCase
import com.example.domain.usecase.product.ProductUseCase
import com.example.feature.home.IViewEvent
import com.example.feature.home.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val productUseCase: ProductUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val updateBasketUseCase: UpdateBasketUseCase,
    private val getBasketQuantityByIdUseCase: GetBasketQuantityByIdUseCase,
    private val removeBasketUseCase: RemoveBasketUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val addBasketUseCase: AddBasketUseCase,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<DetailUiState, DetailUiEvent>() {

    val productId = savedStateHandle.get<String>("productId")?.toInt()

    private val _quantity = MutableStateFlow(0)
    val quantity = _quantity.asStateFlow()

    init {
        productId?.let {
            getProductById(it)
            checkFavoriteStatus(it)
            checkQuantity(it)
        }
    }

    private fun getProductById(productId: Int) {
        viewModelScope.launch {
            productUseCase.invoke(productId).collect() {
                when (it) {
                    is DataState.Error -> {
                        setState { currentState.copy(isLoading = false) }
                        setEvent(DetailUiEvent.SnackBarError(it.apiError?.message))
                    }

                    is DataState.Loading -> {
                        setState { currentState.copy(isLoading = true) }
                    }

                    is DataState.Success -> {
                        setState { currentState.copy(data = it.data, isLoading = false) }
                    }

                }
            }
        }
    }

    fun toggleFavorite(product: Product) {
        viewModelScope.launch {
            if (isFavoriteUseCase.invoke(product.id)) {
                removeFavoriteUseCase(product.id)
            } else {
                addFavoriteUseCase.invoke(product)
            }
            checkFavoriteStatus(product.id)
        }
    }

    fun addBasket(product: Product) {
        viewModelScope.launch {
            addBasketUseCase.invoke(product)
            _quantity.value = 1
        }
    }

    fun incrementQuantity() {
        viewModelScope.launch {
            val newQuantity = _quantity.value + 1
            productId?.let { updateBasketUseCase(it, newQuantity) }
            _quantity.value = newQuantity
        }
    }

    fun decrementQuantity() {
        viewModelScope.launch {
            val newQuantity = _quantity.value - 1
            if (newQuantity > 0) {
                productId?.let { updateBasketUseCase(it, newQuantity) }
                _quantity.value = newQuantity
            } else {
                productId?.let { removeBasketUseCase(it) }
                _quantity.value = 0
            }
        }
    }

    private fun checkQuantity(productId: Int) {
        viewModelScope.launch {
            _quantity.value = getBasketQuantityByIdUseCase.invoke(productId)
        }
    }

    private fun checkFavoriteStatus(productId: Int) {
        viewModelScope.launch {
            val isFavorite = isFavoriteUseCase(productId)
            setState { currentState.copy(isFavorite = isFavorite) }
        }
    }

    override fun createInitialState() = DetailUiState()
    override fun onTriggerEvent(event: DetailUiEvent) {}

}

sealed class DetailUiEvent : IViewEvent {
    class SnackBarError(val message: String?) : DetailUiEvent()
}