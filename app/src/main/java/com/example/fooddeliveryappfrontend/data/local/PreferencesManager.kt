package com.example.fooddeliveryappfrontend.data.local

import android.content.Context
import javax.inject.Inject

// SharedPreferencesManager.kt
class SharedPreferencesManager @Inject constructor(
    private val context: Context
) {
    private val prefs = context.getSharedPreferences("FoodDeliveryPrefs", Context.MODE_PRIVATE)

    fun saveAuthToken(token: String) {
        prefs.edit().putString("auth_token", token).apply()
    }

    fun getAuthToken(): String? = prefs.getString("auth_token", null)

    fun clearAuthToken() {
        prefs.edit().remove("auth_token").apply()
    }
}