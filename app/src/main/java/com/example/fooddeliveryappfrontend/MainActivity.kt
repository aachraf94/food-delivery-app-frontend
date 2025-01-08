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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.*
import androidx.navigation.NavHostController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.fooddeliveryappfrontend.ui.screens.profile.ProfileScreen
import com.example.fooddeliveryappfrontend.ui.screens.restaurant.MenuScreen

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodDeliveryAppFrontendTheme {
                val navController = rememberNavController()

                // Check if current screen should show bottom navigation
                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val shouldShowBottomBar = remember(currentBackStackEntry?.destination?.route) {
                    currentBackStackEntry?.destination?.route in setOf(
                        Screen.Home.route,
                        Screen.Favorites.route,
                        Screen.Profile.route
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        bottomBar = {
                            if (shouldShowBottomBar) {
                                FoodDeliveryBottomNavigation(navController)
                            }
                        }
                    ) { paddingValues ->
                        NavHost(
                            navController = navController,
                            startDestination = Screen.Login.route,
                            modifier = Modifier.padding(paddingValues)
                        ) {
                            // Auth flows
                            composable(Screen.Login.route) {
                                LoginScreen(navController = navController)
                            }
                            composable(Screen.Register.route) {
                                RegisterScreen(navController = navController)
                            }
                            /*composable(Screen.ForgotPassword.route) {
                                ForgotPasswordScreen(navController = navController)
                            }*/

                            // Main flows (with bottom navigation)
                            composable(Screen.Home.route) {
                                HomeScreen(navController = navController)
                            }
                            /*composable(Screen.Favorites.route) {
                                FavoritesScreen(navController = navController)
                            } */
                            composable(Screen.Profile.route) {
                                ProfileScreen(navController = navController)
                            }

                            // Other screens
                            composable(
                                route = Screen.RestaurantDetail.route,
                                arguments = listOf(
                                    navArgument("restaurantId") { type = NavType.StringType }
                                )
                            ) { backStackEntry ->
                                val restaurantId = backStackEntry.arguments?.getString("restaurantId")
                                MenuScreen(
                                    restaurantId = restaurantId ?: "",
                                    navController = navController
                                )
                            }
                           /* composable(Screen.Cart.route) {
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


//class MainActivity : ComponentActivity() {
//    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            FoodDeliveryAppFrontendTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) {
//                    Surface(color = MaterialTheme.colorScheme.background) {
//                        val navController = rememberNavController()
//
//                        NavHost(
//                            navController = navController,
//                            startDestination = Screen.Login.route
//                        ) {
//                            composable(Screen.Login.route) {
//                                LoginScreen(navController = navController)
//                            }
//                            composable(Screen.Register.route) {
//                                RegisterScreen(navController = navController)
//                            }
//                            /*composable(Screen.ForgotPassword.route) {
//                                ForgotPasswordScreen(navController = navController)
//                            }*/
//                            composable(Screen.Home.route) {
//                                HomeScreen(navController = navController)
//                            }
//                            /*composable(
//                                route = Screen.RestaurantDetail.route,
//                                arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
//                            ) { backStackEntry ->
//                                val restaurantId = backStackEntry.arguments?.getString("restaurantId")
//                                RestaurantDetailScreen(
//                                    restaurantId = restaurantId ?: "",
//                                    navController = navController
//                                )
//                            }
//                            composable(Screen.Cart.route) {
//                                CartScreen(navController = navController)
//                            }
//                            composable(Screen.OrderConfirmation.route) {
//                                OrderConfirmationScreen(navController = navController)
//                            }*/
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
