package com.example.fooddeliveryappfrontend.ui.navigation

sealed class Screen(val route: String) {
    // Bottom Navigation Routes
    object Home : Screen("home")
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
    object Welcome : Screen("welcome")

    // Other Routes
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object ResetPassword : Screen("reset_password")
    object RestaurantDetail : Screen("restaurant/{restaurantId}") {
        fun createRoute(restaurantId: String) = "restaurant/$restaurantId"
    }
    object Cart : Screen("cart")
    object OrderConfirmation : Screen("order_confirmation")
}