package com.example.fooddeliveryappfrontend.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object RestaurantDetails : Screen("restaurant/{restaurantId}")
    object Cart : Screen("cart")
    object Profile : Screen("profile")
    object Orders : Screen("orders")

    fun withArgs(vararg args: String): String {
        return buildString {
            append(route)
            args.forEach { arg ->
                append("/$arg")
            }
        }
    }
}