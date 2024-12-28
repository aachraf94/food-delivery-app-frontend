package com.example.fooddeliveryappfrontend.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
//            HomeScreen(navController)
        }
        composable(Screen.RestaurantDetails.route) {
//            RestaurantDetailsScreen(navController)
        }
        composable(Screen.Cart.route) {
//            CartScreen(navController)
        }
        composable(Screen.Profile.route) {
//            ProfileScreen(navController)
        }
        composable(Screen.Orders.route) {
//            OrdersScreen(navController)
        }
    }
}