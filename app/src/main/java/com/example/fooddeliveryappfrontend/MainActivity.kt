package com.example.fooddeliveryappfrontend

import RegisterViewModel
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.fooddeliveryappfrontend.data.repository.StaticUserRepository
import com.example.fooddeliveryappfrontend.screens.auth.register.RegisterScreen
import com.example.fooddeliveryappfrontend.ui.theme.FoodDeliveryAppFrontendTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Use the StaticUserRepository
        val staticRepository = StaticUserRepository()
        val registerViewModel = RegisterViewModel(staticRepository)

        setContent {
            FoodDeliveryAppFrontendTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController() // Create a NavController instance
                    RegisterScreen(
                        navController = navController,
                        viewModel = registerViewModel
                    )
                }
            }
        }
    }
}
