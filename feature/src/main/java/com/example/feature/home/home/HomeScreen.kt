package com.example.feature.home.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.feature.home.component.product.ProductCard
import com.example.feature.home.component.product.ProductCardShimmer
import com.example.feature.home.component.product.ProductHeader

@Composable
fun HomeScreen(onNavigateToProductDetail: (Any?) -> Unit) {
    val viewModel: HomeViewModel = hiltViewModel()

    val viewState = viewModel.uiState.collectAsState().value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
    ) {
        Column {
            ProductHeader(viewState,viewModel)
            Spacer(Modifier.height(5.dp))
            LazyColumn(
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                if (viewState.isLoading) {
                    items(10) {
                        ProductCardShimmer()
                    }
                } else {
                    viewState.data?.let { data ->
                        items(data.size) { items ->
                            ProductCard(
                                data = data.get(items),
                                onNavigateToProductDetail
                            )
                        }
                    }
                }
            }

        }
    }
}