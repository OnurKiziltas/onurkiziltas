package com.example.onurkiziltas.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.feature.home.basket.BasketViewModel
import com.example.onurkiziltas.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavigationBar(navController: NavHostController) {

    val basketIconVector = ImageVector.Companion.vectorResource(id = R.drawable.ic_basket)

    val items = listOf(
        BottomNavItem("Home", "home", Icons.Default.Home),
        BottomNavItem("Favorites", "favorites", Icons.Default.Favorite),
        BottomNavItem("Basket", "basket", basketIconVector)
    )

    NavigationBar {
        val currentRoute =
            navController.currentBackStackEntryAsState().value?.destination?.route

        val basketViewModel: BasketViewModel = hiltViewModel()
        val basketItemCount = basketViewModel.basket.collectAsState().value.sumOf { it.quantity }

        items.forEach { item ->
            val isSelected = currentRoute == item.route
            NavigationBarItem(
                icon = {
                    if (item.route == "basket" && basketItemCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text(text = basketItemCount.toString())
                                }
                            }
                        ) {
                            Icon(
                                item.icon,
                                contentDescription = item.title
                            )
                        }
                    } else {
                        Icon(
                            item.icon,
                            contentDescription = item.title
                        )
                    }
                },
                label = { Text(item.title) },
                selected = isSelected,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    unselectedIconColor = Color.Gray,
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.Transparent
                ),
                onClick = {
                    if (!isSelected) {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = false
                        }
                    }
                }
            )
        }
    }
}
