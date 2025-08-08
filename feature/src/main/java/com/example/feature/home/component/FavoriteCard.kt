package com.example.feature.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil3.compose.rememberAsyncImagePainter
import com.example.domain.models.Product
import com.example.domain.models.ProductItemWithQuantity
import com.example.domain.util.ellipsize
import com.example.feature.home.basket.BasketViewModel
import com.example.feature.home.favorites.FavoriteViewModel

@Composable
fun FavoriteCard(product : Product, productItemWithQuantity: ProductItemWithQuantity, viewModel: FavoriteViewModel = hiltViewModel(), onNavigateToProductDetail: (Any?) -> Unit) {
    Card(
        onClick = {onNavigateToProductDetail("${product.id}")},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFEFEF)) // Arka plan rengi
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            ) {
                Image(
                    painter = rememberAsyncImagePainter(product.images.first()),
                    contentDescription = product.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )

                IconButton(
                    onClick = { viewModel.removeFavorite(product.id) },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .clip(CircleShape)
                        .size(40.dp)
                        .background(Color.White)
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Favorite",
                        tint = Color.Red,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, top = 8.dp, end = 12.dp, bottom = 12.dp)
            ) {
                Text(
                    text = product.title,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
                Text(
                    text = product.ellipsize(),
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${product.price.toInt()} TL",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if(productItemWithQuantity.quantity == 0){
                            IconButton(onClick = { viewModel.addBasket(product) }) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = "add", tint = Color.Red)
                            }
                        }else{
                            IconButton(onClick = { viewModel.onQuantityChange(productItemWithQuantity.id,productItemWithQuantity.quantity - 1) }) {
                                Icon(imageVector = Icons.Default.Remove, contentDescription = "Decrease", tint = Color.Gray)
                            }
                            Text(
                                text = "${productItemWithQuantity.quantity}",
                                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            )
                            IconButton(onClick = { viewModel.onQuantityChange(productItemWithQuantity.id,productItemWithQuantity.quantity + 1) }) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = "Increase", tint = Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }
}