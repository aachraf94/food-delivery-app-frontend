package com.example.fooddeliveryappfrontend.viewModels

import android.content.ContentValues.TAG
import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.fooddeliveryappfrontend.data.api.ApiClient
import com.example.fooddeliveryappfrontend.data.api.LoginRequest
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoginViewModel : ViewModel() {
    private val authService = ServiceProvider.authService
    private lateinit var preferencesHelper: PreferencesHelper

    fun init(context: Context) {
        preferencesHelper = PreferencesHelper(context)
    }

    suspend fun login(email: String, password: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = authService.login(LoginRequest(email, password))
                if (response.isSuccessful) {
                    val token = response.body()?.token ?: return@withContext false
                    preferencesHelper.saveToken(token)
                    true
                } else {
                    false
                }
            } catch (e: Exception) {
                false
            }
        }
    }

    fun isLoggedIn(): Boolean {
        return preferencesHelper.getToken() != null
    }

    fun clearToken() {
        if (::preferencesHelper.isInitialized) {
            Log.d(TAG, "Clearing token from ViewModel")
            preferencesHelper.clearToken()
        } else {
            Log.w(TAG, "Attempted to clear token before initialization")
        }
    }

}
