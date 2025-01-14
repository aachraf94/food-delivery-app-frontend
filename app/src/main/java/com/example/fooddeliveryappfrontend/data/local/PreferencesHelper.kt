package com.example.fooddeliveryappfrontend.data.local

import android.content.ContentValues.TAG
import android.content.Context
import android.content.SharedPreferences
import android.util.Log


object PreferencesManager {
    private var instance: PreferencesHelper? = null
    private const val PREFS_NAME = "food_delivery_prefs"
    private const val KEY_TOKEN = "JWT_TOKEN"

    @Synchronized
    fun getInstance(context: Context): PreferencesHelper {
        return instance ?: kotlin.run {
            val appContext = context.applicationContext
            PreferencesHelper(appContext).also { instance = it }
        }
    }
}


class PreferencesHelper(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("food_delivery_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        prefs.edit().putString("JWT_TOKEN", token).apply()
    }

    fun getToken(): String? {
        return prefs.getString("JWT_TOKEN", null)
    }

    fun clearToken() {
        prefs.edit().remove("JWT_TOKEN").apply()
    }

    companion object {
        private const val PREFS_NAME = "food_delivery_prefs"
        private const val KEY_TOKEN = "JWT_TOKEN"
    }
}



//
//// SharedPreferencesManager.kt
//class SharedPreferencesManager @Inject constructor(
//    private val context: Context
//) {
//    private val prefs = context.getSharedPreferences("FoodDeliveryPrefs", Context.MODE_PRIVATE)
//    private val gson = Gson()
//
//    companion object {
//        private const val KEY_AUTH_TOKEN = "auth_token"
//        private const val KEY_USER_INFO = "user_info"
//        private const val KEY_LAST_LOGIN = "last_login"
//    }
//
//    fun saveAuthToken(token: String) {
//        prefs.edit()
//            .putString(KEY_AUTH_TOKEN, token)
//            .putLong(KEY_LAST_LOGIN, System.currentTimeMillis())
//            .apply()
//    }
//
//    fun getAuthToken(): String? = prefs.getString(KEY_AUTH_TOKEN, null)
//
//    fun saveUserInfo(user: User) {
//        val userJson = gson.toJson(user)
//        prefs.edit().putString(KEY_USER_INFO, userJson).apply()
//    }
//
//    fun getUserInfo(): User? {
//        val userJson = prefs.getString(KEY_USER_INFO, null)
//        return userJson?.let {
//            try {
//                gson.fromJson(it, User::class.java)
//            } catch (e: JsonSyntaxException) {
//                null
//            }
//        }
//    }
//
//    fun clearUserData() {
//        prefs.edit()
//            .remove(KEY_AUTH_TOKEN)
//            .remove(KEY_USER_INFO)
//            .remove(KEY_LAST_LOGIN)
//            .apply()
//    }
//
//    fun isLoggedIn(): Boolean {
//        return getAuthToken() != null
//    }
//}