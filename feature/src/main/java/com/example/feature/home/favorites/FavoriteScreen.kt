package com.example.feature.home.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.feature.home.component.FavoriteCard
import com.example.feature.home.component.topbar.TopBar


@Composable
fun FavoriteScreen(onNavigateToProductDetail: (Any?) -> Unit,onNavigateBack : () -> Unit) {

    val viewModel: FavoriteViewModel = hiltViewModel()
    val favorites = viewModel.favorites.collectAsState().value
    val productItemWithQuantity = viewModel.productItemWithQuantity.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.getAllFavorites()
    }

    Scaffold(
        topBar = { TopBar("FAVORITE",onNavigateBack,false) }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if(favorites.size > 0 && productItemWithQuantity.size > 0){
                items(favorites.size) { product ->
                    FavoriteCard(favorites.get(product),productItemWithQuantity.get(product),viewModel,onNavigateToProductDetail)
                }
            }
        }
    }
}
