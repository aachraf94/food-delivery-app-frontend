package com.example.fooddeliveryappfrontend.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.api.AuthService
import com.example.fooddeliveryappfrontend.data.api.RegisterRequest
import com.example.fooddeliveryappfrontend.data.api.RegisterResponse
import com.example.fooddeliveryappfrontend.data.api.RegistrationState
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authService: AuthService = ServiceProvider.authService
) : ViewModel() {
    private val _registrationState = MutableStateFlow<RegistrationState>(RegistrationState.Idle)
    val registrationState = _registrationState.asStateFlow()

    fun register(registerRequest: RegisterRequest) {
        viewModelScope.launch {
            _registrationState.value = RegistrationState.Loading
            try {
                Log.d("RegisterViewModel", "Sending request: $registerRequest")
                val response = authService.register(registerRequest)
                Log.d("RegisterViewModel", "Response code: ${response.code()}")
                Log.d("RegisterViewModel", "Response headers: ${response.headers()}")

                if (response.isSuccessful) {
                    Log.d("RegisterViewModel", "Successful response body: ${response.body()}")
                    response.body()?.let { registerResponse ->
                        if (registerResponse.success) {
                            _registrationState.value = RegistrationState.Success(registerResponse.message)
                        } else {
                            val errorMessage = registerResponse.error ?: registerResponse.message
                            Log.e("RegisterViewModel", "Error in response: $errorMessage")
                            _registrationState.value = RegistrationState.Error(errorMessage)
                        }
                    } ?: run {
                        Log.e("RegisterViewModel", "Empty response body")
                        _registrationState.value = RegistrationState.Error("Registration failed: Empty response")
                    }
                } else {
                    // Parse error response
                    val errorBody = response.errorBody()?.string()
                    Log.e("RegisterViewModel", "Error response body: $errorBody")

                    try {
                        val errorResponse = Gson().fromJson(errorBody, RegisterResponse::class.java)
                        val errorMessage = errorResponse?.error ?: "Registration failed"
                        Log.e("RegisterViewModel", "Parsed error message: $errorMessage")
                        _registrationState.value = RegistrationState.Error(errorMessage)
                    } catch (e: Exception) {
                        Log.e("RegisterViewModel", "Error parsing error response", e)
                        _registrationState.value = RegistrationState.Error(errorBody ?: "Registration failed")
                    }
                }
            } catch (e: Exception) {
                Log.e("RegisterViewModel", "Exception during registration", e)
                _registrationState.value = RegistrationState.Error(e.message ?: "Registration failed")
            }
        }
    }
}