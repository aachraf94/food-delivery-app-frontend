package com.example.fooddeliveryappfrontend
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.ui.screens.auth.LoginScreen
import com.example.fooddeliveryappfrontend.ui.screens.auth.RegisterScreen
import com.example.fooddeliveryappfrontend.ui.screens.home.HomeScreen
import com.example.fooddeliveryappfrontend.ui.theme.FoodDeliveryAppFrontendTheme


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodDeliveryAppFrontendTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Surface(color = MaterialTheme.colorScheme.background) {
                        val navController = rememberNavController()

                        NavHost(
                            navController = navController,
                            startDestination = Screen.Login.route
                        ) {
                            composable(Screen.Login.route) {
                                LoginScreen(navController = navController)
                            }
                            composable(Screen.Register.route) {
                                RegisterScreen(navController = navController)
                            }
                            /*composable(Screen.ForgotPassword.route) {
                                ForgotPasswordScreen(navController = navController)
                            }*/
                            composable(Screen.Home.route) {
                                HomeScreen(navController = navController)
                            }
                            /*composable(
                                route = Screen.RestaurantDetail.route,
                                arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val restaurantId = backStackEntry.arguments?.getString("restaurantId")
                                RestaurantDetailScreen(
                                    restaurantId = restaurantId ?: "",
                                    navController = navController
                                )
                            }
                            composable(Screen.Cart.route) {
                                CartScreen(navController = navController)
                            }
                            composable(Screen.OrderConfirmation.route) {
                                OrderConfirmationScreen(navController = navController)
                            }*/
                        }
                    }
                }
            }
        }
    }
}
