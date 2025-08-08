package com.example.feature.home.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.domain.models.Product
import com.example.feature.home.component.topbar.ProductDetailTopBar
import com.example.feature.home.component.product.ProductImageSection
import com.example.feature.home.component.product.ProductInfoSection

@Composable
fun ProductDetailScreen(onNavigateBack : () -> Unit) {

    val viewModel: DetailViewModel = hiltViewModel()
    val viewState = viewModel.uiState.collectAsState().value

    val data = viewState.data
    val isFavorite = viewState.isFavorite

    Scaffold(
        topBar = { data?.let { ProductDetailTopBar(it.title, { viewModel.toggleFavorite(data) },isFavorite,onNavigateBack) } },
        bottomBar = {data?.let { AddToCartButton(viewModel,it ) } }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
        ) {
            data?.let { ProductImageSection(it.images,it.discountPercentage) }
            data?.let { ProductInfoSection(it) }
        }
    }
}

@Composable
fun AddToCartButton(viewModel: DetailViewModel = hiltViewModel(),product : Product) {

    val quantity by viewModel.quantity.collectAsState()

    if (quantity == 0) {
        Button(
            onClick = { viewModel.addBasket(product)},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text(
                text = "ADD TO CART",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.padding(8.dp)
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(Color.Black, shape = RoundedCornerShape(12.dp)),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.decrementQuantity() },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease Quantity",
                    tint = Color.White
                )
            }

            Text(
                text = "$quantity",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )

            IconButton(
                onClick = { viewModel.incrementQuantity() },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase Quantity",
                    tint = Color.White
                )
            }
        }
    }
}