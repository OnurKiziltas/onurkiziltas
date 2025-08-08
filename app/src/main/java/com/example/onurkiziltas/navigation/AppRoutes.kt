package com.example.onurkiziltas.navigation

import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppRoutes(val route: String) {
    data object Home : AppRoutes("home")
    data object Favorites : AppRoutes("favorites")
    data object Basket : AppRoutes("basket")
    data object OrderSummary : AppRoutes("ordersummary")
    data object Pay : AppRoutes("pay")

    data object ProductDetail : AppRoutes("productdetail/{productId}") {
        fun createRoute(productId: String) = "productdetail/$productId"
    }
}

data class BottomNavItem(val title: String, val route: String, val icon: ImageVector)
