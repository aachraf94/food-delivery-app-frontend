package com.example.fooddeliveryappfrontend.ui

import android.content.ContentValues.TAG
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.ui.screens.auth.LoginScreen
import com.example.fooddeliveryappfrontend.ui.screens.auth.RegisterScreen
import com.example.fooddeliveryappfrontend.ui.screens.home.HomeScreen
import com.example.fooddeliveryappfrontend.ui.screens.profile.ProfileScreen
import com.example.fooddeliveryappfrontend.viewModels.LoginViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.fooddeliveryappfrontend.ui.screens.cart.CartScreen
import com.example.fooddeliveryappfrontend.ui.screens.restaurant.MenuScreen
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel

import com.example.fooddeliveryappfrontend.viewModels.RestaurantViewModel


@Composable
fun MainActivityScreen( navController: NavHostController, context: Context, cartViewModel: CartViewModel) {
    val loginViewModel: LoginViewModel = viewModel()
    val restaurantViewModel: RestaurantViewModel = viewModel()
    remember {
        loginViewModel.init(context)
        true // Return true to avoid re-executing this block
    }

    // Initialize ViewModel with context
    LaunchedEffect(Unit) {
        if (loginViewModel.isLoggedIn()) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }
    }


    Scaffold(
//bottomBar = {
//    if (shouldShowBottomBar) {
//        FoodDeliveryBottomNavigation(navController)
//    }
//}
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Auth flows
            composable(Screen.Login.route) {
                LoginScreen(navController = navController, viewModel = loginViewModel)
            }
            composable(Screen.Register.route) {
                RegisterScreen(navController = navController)
            }
            /*composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(navController = navController)
            }*/

            // Main flows (with bottom navigation)
            composable(Screen.Home.route) {
                HomeScreen(navController = navController, viewModel = restaurantViewModel, context = context)
            }
            /*composable(Screen.Favorites.route) {
                FavoritesScreen(navController = navController)
            } */
            composable(Screen.Profile.route) {
                ProfileScreen(navController = navController)
            }

            composable(
                route = "restaurant/{restaurantId}",
                arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val restaurantId = backStackEntry.arguments?.getString("restaurantId") ?: return@composable
                MenuScreen(
                    navController = navController,
                    viewModel = restaurantViewModel,
                    restaurantId = restaurantId,
                    cartViewModel = cartViewModel
                )
            }
            composable(Screen.Cart.route) {
                CartScreen(navController = navController, viewModel = cartViewModel)
            }

            // Other screens
            /*composable(
                route = Screen.RestaurantDetail.route,
                arguments = listOf(
                    navArgument("restaurantId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val restaurantId = backStackEntry.arguments?.getString("restaurantId")
                )
            } */

             /*composable(Screen.OrderConfirmation.route) {
                 OrderConfirmationScreen(navController = navController)
             }*/
        }
    }
}