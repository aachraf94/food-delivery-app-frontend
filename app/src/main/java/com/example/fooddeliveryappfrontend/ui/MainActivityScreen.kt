package com.example.fooddeliveryappfrontend.ui

import android.content.ContentValues.TAG
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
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
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.fooddeliveryappfrontend.ui.screens.cart.CartScreen
import com.example.fooddeliveryappfrontend.ui.screens.favorites.FavoritesScreen
import com.example.fooddeliveryappfrontend.ui.screens.profile.ResetPasswordScreen
import com.example.fooddeliveryappfrontend.ui.screens.restaurant.MenuScreen
import com.example.fooddeliveryappfrontend.ui.screens.welcome.WelcomeScreen
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel
import com.example.fooddeliveryappfrontend.viewModels.FavoritesViewModel
import com.example.fooddeliveryappfrontend.viewModels.OrderViewModel
import com.example.fooddeliveryappfrontend.viewModels.ProfileViewModel
import com.example.fooddeliveryappfrontend.viewModels.RegisterViewModel

import com.example.fooddeliveryappfrontend.viewModels.RestaurantViewModel


@Composable
fun MainActivityScreen( navController: NavHostController, context: Context, cartViewModel: CartViewModel, profileViewModel: ProfileViewModel)
{
    val loginViewModel: LoginViewModel = viewModel()
    val restaurantViewModel: RestaurantViewModel = viewModel()
    val favoritesViewModel: FavoritesViewModel = viewModel()
    val registerViewModel: RegisterViewModel = viewModel()
    val orderViewModel: OrderViewModel = viewModel()


    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val shouldShowBottomBar = remember(currentBackStackEntry?.destination?.route) {
        currentBackStackEntry?.destination?.route in setOf(
            Screen.Home.route,
            Screen.Favorites.route,
            Screen.Profile.route,
            Screen.Cart.route,
            Screen.RestaurantDetail.route

        )
    }

    remember {
        loginViewModel.init(context)
        true // Return true to avoid re-executing this block
    }

    // Initialize ViewModel with context
    LaunchedEffect(Unit) {
        favoritesViewModel.init(context)
        if (loginViewModel.isLoggedIn()) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Welcome.route) { inclusive = true }
            }
        }
    }


    Scaffold(
    bottomBar = {
    if (shouldShowBottomBar) {
        FoodDeliveryBottomNavigation(navController)
    }
}
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Welcome.route,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(Screen.Welcome.route) {
                WelcomeScreen(navController = navController)
            }
            // Auth flows
            composable(Screen.Login.route) {
                LoginScreen(navController = navController, viewModel = loginViewModel)
            }
            composable(Screen.Register.route) {
                RegisterScreen(navController = navController, viewModel = registerViewModel )
            }

            composable(Screen.Home.route) {
                HomeScreen(navController = navController, viewModel = restaurantViewModel, context = context, favoritesViewModel = favoritesViewModel, loginViewModel = loginViewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(navController = navController, viewModel = profileViewModel)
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
                CartScreen(navController = navController, viewModel = cartViewModel, orderViewModel = orderViewModel, loginViewModel = loginViewModel)
            }

            composable(Screen.ResetPassword.route) {
                ResetPasswordScreen(
                    navController = navController,
                    viewModel = profileViewModel
                )
            }

            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    navController = navController,
                    viewModel = favoritesViewModel
                )

        }

            /*composable(Screen.OrderConfirmation.route) {
                OrderConfirmationScreen(navController = navController)
            }*/

            /*composable(Screen.ForgotPassword.route) {
              ForgotPasswordScreen(navController = navController)
          }*/



        }
}



}

@Composable
fun FoodDeliveryBottomNavigation(navController: NavHostController) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    // Enhanced Bottom Navigation
    NavigationBar(
        containerColor = Color.White,
        modifier = Modifier
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .shadow(8.dp, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = "Home",
                    tint = if (currentRoute == Screen.Home.route) Color(0xFFFFC107) else Color.Gray
                )
            },
            label = null,
            selected = currentRoute == Screen.Home.route,
            onClick = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Home.route) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Favorites",
                    tint = if (currentRoute == Screen.Favorites.route) Color(0xFFFFC107) else Color.Gray
                )
            },
            label = null,
            selected = currentRoute == Screen.Favorites.route,
            onClick = {
                navController.navigate(Screen.Favorites.route) {
                    popUpTo(Screen.Home.route) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Profile",
                    tint = if (currentRoute == Screen.Profile.route) Color(0xFFFFC107) else Color.Gray
                )
            },
            label = null,
            selected = currentRoute == Screen.Profile.route,
            onClick = {
                navController.navigate(Screen.Profile.route) {
                    popUpTo(Screen.Home.route) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }
}
