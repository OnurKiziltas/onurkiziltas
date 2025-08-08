package com.example.feature.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun QuantitySelector(
    quantity: Int,
    onAddClick: () -> Unit,
    onRemoveClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (quantity == 0) {
        IconButton(
            onClick = onAddToCartClick,
            modifier = modifier
                .clip(CircleShape)
                .size(36.dp)
                .background(Color.Black)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add to cart",
                tint = Color.White
            )
        }
    } else {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onRemoveClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(36.dp)
                    .background(Color.LightGray)
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Remove one",
                    tint = Color.Black
                )
            }
            Text(
                text = quantity.toString(),
                style = MaterialTheme.typography.titleMedium
            )
            IconButton(
                onClick = onAddClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(36.dp)
                    .background(Color.Black)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add one",
                    tint = Color.White
                )
            }
        }
    }
}