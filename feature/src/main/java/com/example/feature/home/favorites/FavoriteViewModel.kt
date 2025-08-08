package com.example.feature.home.favorites

import androidx.lifecycle.viewModelScope
import com.example.domain.models.ProductItemWithQuantity
import com.example.domain.models.Product
import com.example.domain.usecase.basket.AddBasketUseCase
import com.example.domain.usecase.basket.GetBasketQuantityByIdUseCase
import com.example.domain.usecase.basket.RemoveBasketUseCase
import com.example.domain.usecase.basket.UpdateBasketUseCase
import com.example.domain.usecase.favorites.GetFavoritesUseCase
import com.example.domain.usecase.favorites.RemoveFavoriteUseCase
import com.example.feature.home.IViewEvent
import com.example.feature.home.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val getFavoriteUseCase: GetFavoritesUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val removeBasketUseCase: RemoveBasketUseCase,
    private val updateBasketUseCase: UpdateBasketUseCase,
    private val getBasketQuantityByIdUseCase: GetBasketQuantityByIdUseCase,
    private val addBasketUseCase: AddBasketUseCase,
    private val addBasketQuantityByIdUseCase: GetBasketQuantityByIdUseCase
) : BaseViewModel<FavoriteUiState, FavoriteUiEvent>() {

    private val _favorites: MutableStateFlow<List<Product>> = MutableStateFlow(emptyList())
    val favorites: MutableStateFlow<List<Product>> get() = _favorites

    private val _productItemWithQuantity: MutableStateFlow<List<ProductItemWithQuantity>> = MutableStateFlow(emptyList())
    val productItemWithQuantity: MutableStateFlow<List<ProductItemWithQuantity>> get() = _productItemWithQuantity

    init {
        getAllFavorites()
    }

    fun getAllFavorites() {
        viewModelScope.launch {
            getFavoriteUseCase.invoke().collect { items ->
                _favorites.value = items
                val newItems = items.map { item ->
                    val quantity = getBasketQuantityByIdUseCase(item.id)
                    ProductItemWithQuantity(
                        id = item.id,
                        title = item.title,
                        price = item.price,
                        images = item.images.firstOrNull(),
                        quantity = quantity,
                        description = item.description,
                        discountPercentage = item.discountPercentage
                    )
                }
                _productItemWithQuantity.value = newItems
            }
        }
    }

    fun removeFavorite(productId: Int) {
        viewModelScope.launch {
            removeFavoriteUseCase(productId)
            getAllFavorites()
        }
    }

    fun onQuantityChange(productId: Int, newQuantity: Int) {
        viewModelScope.launch {
            if (newQuantity > 0) {
                updateBasketUseCase.invoke(productId, newQuantity)
            } else {
                removeBasketUseCase(productId)
            }
        }
        getAllFavorites()
    }

    fun addBasket(product: Product) {
        viewModelScope.launch {
            addBasketUseCase.invoke(product)
            getAllFavorites()
        }
    }


    override fun createInitialState() = FavoriteUiState()
    override fun onTriggerEvent(event: FavoriteUiEvent) {}


}

sealed class FavoriteUiEvent : IViewEvent {
    class SnackBarError(val message: String?) : FavoriteUiEvent()
}