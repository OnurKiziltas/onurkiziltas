package com.example.feature.home.basket

import androidx.lifecycle.viewModelScope
import com.example.domain.models.ProductItemWithQuantity
import com.example.domain.usecase.basket.GetBasketQuantityByIdUseCase
import com.example.domain.usecase.basket.GetBasketUseCase
import com.example.domain.usecase.basket.RemoveAllBasketUseCase
import com.example.domain.usecase.basket.RemoveBasketUseCase
import com.example.domain.usecase.basket.UpdateBasketUseCase
import com.example.feature.home.IViewEvent
import com.example.feature.home.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BasketViewModel @Inject constructor(
    private val getBasketUseCase: GetBasketUseCase,
    private val removeBasketUseCase: RemoveBasketUseCase,
    private val removeAllBasketUseCase: RemoveAllBasketUseCase,
    private val updateBasketUseCase: UpdateBasketUseCase,
    private val getBasketQuantityByIdUseCase: GetBasketQuantityByIdUseCase
) : BaseViewModel<BasketUiState, FavoriteUiEvent>() {

    private val _basket: MutableStateFlow<List<ProductItemWithQuantity>> = MutableStateFlow(emptyList())
    val basket: MutableStateFlow<List<ProductItemWithQuantity>> get() = _basket


    init {
        getAllBasket()
    }

    private fun getAllBasket() {
        viewModelScope.launch {
            getBasketUseCase.invoke().collect { items ->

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
                _basket.value = newItems

            }
        }
    }


    fun removeBasket(productId: Int) {
        viewModelScope.launch {
            removeBasketUseCase(productId)
            getAllBasket()
        }
    }

    fun removeAllBasket() {
        viewModelScope.launch {
            removeAllBasketUseCase.invoke()
        }
    }

    fun onQuantityChange(productId: Int, newQuantity: Int) {
        viewModelScope.launch {
            if (newQuantity > 0) {
                updateBasketUseCase.invoke(productId, newQuantity)
            } else {
                removeBasketUseCase(productId)
            }
            getAllBasket()
        }
    }


    override fun createInitialState() = BasketUiState()
    override fun onTriggerEvent(event: FavoriteUiEvent) {}


}

sealed class FavoriteUiEvent : IViewEvent {
    class SnackBarError(val message: String?) : FavoriteUiEvent()
}