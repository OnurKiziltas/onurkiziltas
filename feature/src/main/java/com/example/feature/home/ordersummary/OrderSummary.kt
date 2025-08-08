package com.example.feature.home.ordersummary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.domain.models.User
import com.example.feature.home.basket.BasketViewModel
import com.example.feature.home.component.ordersummary.ProductSummaryCard
import com.example.feature.home.component.ordersummary.UserInformationCard

@Composable
fun OrderSummaryScreen(
    onNavigateToHome: () -> Unit
) {
    val viewmodel : BasketViewModel = hiltViewModel()
    val user = User

    val data = viewmodel.basket.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        UserInformationCard(user = user)

        Spacer(modifier = Modifier.height(16.dp))

        ProductSummaryCard(basketItems = data)

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                viewmodel.removeAllBasket()
                onNavigateToHome()},
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text(
                text = "Ana Sayfa",
                style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}