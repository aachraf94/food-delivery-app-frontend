package com.example.fooddeliveryappfrontend.viewModels

import android.content.ContentValues.TAG
import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import com.bumptech.glide.load.engine.Resource
import com.example.fooddeliveryappfrontend.data.api.ForgotPasswordRequest
import com.example.fooddeliveryappfrontend.data.api.LoginRequest
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider.authService
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.data.local.PreferencesManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

class LoginViewModel : ViewModel() {
    companion object {
        private const val TAG = "LoginViewModel"
    }

    private val authService = ServiceProvider.authService
    private var preferencesHelper: PreferencesHelper? = null



    fun init(context: Context) {
        preferencesHelper = PreferencesManager.getInstance(context)
        Log.d(TAG, "LoginViewModel initialized with PreferencesHelper")
    }

//    fun init(context: Context) {
//        if (preferencesHelper == null) {
//            Log.d(TAG, "Initializing PreferencesHelper")
//            preferencesHelper = PreferencesHelper(context)
//        }
//    }

    suspend fun login(email: String, password: String): Boolean {
        // Check if initialized
        if (preferencesHelper == null) {
            Log.e(TAG, "PreferencesHelper not initialized. Make sure init() is called first.")
            return false
        }

        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Attempting login for email: $email")
                val response = authService.login(LoginRequest(email, password))

                Log.d(TAG, "Response code: ${response.code()}")
                Log.d(TAG, "Headers: ${response.headers()}")

                // Log the raw response body
                val rawResponse = response.raw().toString()
                Log.d(TAG, "Raw response: $rawResponse")

                if (response.isSuccessful) {
                    val body = response.body()
                    Log.d(TAG, "Response body: $body")
                    Log.d(TAG, "Success field: ${body?.success}")
                    Log.d(TAG, "Message field: ${body?.message}")
                    Log.d(TAG, "Data field: ${body?.data}")

                    if (body?.success == true) {
                        val token = body.data?.token
                        Log.d(TAG, "Token retrieved: ${token?.take(10)}...")
                        if (token != null) {
                            preferencesHelper?.saveToken(token)
                            true
                        } else {
                            Log.d(TAG, "Token was null")
                            false
                        }
                    } else {
                        Log.d(TAG, "Body success was false or null")
                        false
                    }
                } else {
                    val errorBody = response.errorBody()?.string()
                    Log.d(TAG, "Request not successful. Error body: $errorBody")
                    false
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception during login", e)
                false
            }
        }
    }

    fun isLoggedIn(): Boolean {
        return preferencesHelper?.getToken() != null
    }

    fun clearToken() {
        preferencesHelper?.clearToken()
        Log.d(TAG, "Token cleared")
    }

    suspend fun requestPasswordReset(email: String): Boolean {
        return try {
            val response = authService.forgotPassword(ForgotPasswordRequest(email))
            response.isSuccessful && response.body()?.success == true
        } catch (e: Exception) {
            Log.e("LoginViewModel", "Password reset error", e)
            false
        }
    }
}