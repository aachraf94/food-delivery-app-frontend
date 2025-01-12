package com.example.fooddeliveryappfrontend
import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels

import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.ui.theme.FoodDeliveryAppFrontendTheme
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
import com.example.fooddeliveryappfrontend.ui.MainActivityScreen
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel
import com.example.fooddeliveryappfrontend.viewModels.ProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodDeliveryAppFrontendTheme {
                val context = LocalContext.current
                 val cartViewModel by viewModels<CartViewModel>()
                val profileViewModel by viewModels<ProfileViewModel>()

                val navController = rememberNavController()
                Log.d(TAG, "I willll calll the main screeen ")
                MainActivityScreen(navController = navController, context = context, cartViewModel= cartViewModel, profileViewModel = profileViewModel )

                // Check if current screen should show bottom navigation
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


        }
    }
}


}





