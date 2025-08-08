package com.example.feature.home.basket

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.feature.home.component.basket.BasketBottomBar
import com.example.feature.home.component.basket.BasketItemCard
import com.example.feature.home.component.topbar.TopBar

@Composable
fun BasketScreen(onNavigateToPayScreen: () -> Unit, onNavigateToProductDetail: (Any?) -> Unit,onNavigateBack : () -> Unit) {

    val viewModel: BasketViewModel = hiltViewModel()
    val basket = viewModel.basket.collectAsState().value

    Scaffold(
        topBar = { TopBar("BASKET",onNavigateBack,false) },
        bottomBar = {
            if(basket.isEmpty().not()){
                BasketBottomBar(
                    basket,
                    onCheckoutClick = { onNavigateToPayScreen() }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(basket) { item ->
                    BasketItemCard(item,viewModel, onNavigateToProductDetail)
                }
            }
        }
    }
}