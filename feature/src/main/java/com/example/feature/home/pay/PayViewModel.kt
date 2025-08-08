package com.example.feature.home.pay

import androidx.lifecycle.viewModelScope
import com.example.domain.models.CategoryOption
import com.example.domain.models.DataState
import com.example.domain.models.Product
import com.example.domain.models.ProductItemWithQuantity
import com.example.domain.models.SortOption
import com.example.domain.models.User
import com.example.domain.usecase.product.ProductUseCase
import com.example.feature.home.IViewEvent
import com.example.feature.home.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PayViewModel @Inject constructor(
) : BaseViewModel<PayUiState, HomeUiEvent>() {

    fun set(name: String,email : String,phone : String){
        User.name = name
        User.email = email
        User.phone = phone
    }

    override fun onTriggerEvent(event: HomeUiEvent) {}
    override fun createInitialState() = PayUiState()

}

sealed class HomeUiEvent : IViewEvent {
    class SnackBarError(val message: String?) : HomeUiEvent()
}

