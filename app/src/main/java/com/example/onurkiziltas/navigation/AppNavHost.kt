package com.example.onurkiziltas.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.feature.home.basket.BasketScreen
import com.example.feature.home.detail.ProductDetailScreen
import com.example.feature.home.favorites.FavoriteScreen
import com.example.feature.home.home.HomeScreen
import com.example.feature.home.ordersummary.OrderSummaryScreen
import com.example.feature.home.pay.PayScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = AppRoutes.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                onNavigateToProductDetail = { productId ->
                    navController.navigate(AppRoutes.ProductDetail.createRoute(productId.toString()))
                }
            )
        }

        composable(
            route = AppRoutes.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")
            ProductDetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.Favorites.route) {
            FavoriteScreen(onNavigateToProductDetail = { productId ->
                navController.navigate(AppRoutes.ProductDetail.createRoute(productId.toString()))
            }, onNavigateBack = { navController.popBackStack() })
        }
        composable(AppRoutes.Basket.route) {
            BasketScreen(onNavigateToPayScreen = {
                navController.navigate(AppRoutes.Pay.route)
            }, onNavigateToProductDetail = { productId ->
                navController.navigate(AppRoutes.ProductDetail.createRoute(productId.toString()))
            }, onNavigateBack = { navController.popBackStack() })
        }
        composable(AppRoutes.OrderSummary.route) { OrderSummaryScreen(onNavigateToHome = {
            navController.navigate(AppRoutes.Home.route)
        }) }
        composable(AppRoutes.Pay.route) {
            PayScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToOrderSummaryScreen = {
                    navController.navigate(AppRoutes.OrderSummary.route)
                })
        }
    }
}