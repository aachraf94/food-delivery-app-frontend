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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.fooddeliveryappfrontend.ui.MainActivityScreen
import com.example.fooddeliveryappfrontend.ui.screens.profile.ProfileScreen
//import com.example.fooddeliveryappfrontend.ui.screens.restaurant.MenuScreen
import com.example.fooddeliveryappfrontend.viewModels.LoginViewModel

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodDeliveryAppFrontendTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                MainActivityScreen(navController = navController, context = context )

                // Check if current screen should show bottom navigation
//                val currentBackStackEntry by navController.currentBackStackEntryAsState()
//                val shouldShowBottomBar = remember(currentBackStackEntry?.destination?.route) {
//                    currentBackStackEntry?.destination?.route in setOf(
//                        Screen.Home.route,
//                        Screen.Favorites.route,
//                        Screen.Profile.route
//                    )
//                }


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
}





