package com.example.fooddeliveryappfrontend.screens.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.network.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {
    private val _loginState = MutableStateFlow(LoginState())
    val loginState = _loginState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                _loginState.value = _loginState.value.copy(isLoading = true)
                val response = apiService.login(mapOf(
                    "email" to email,
                    "password" to password
                ))
                if (response.isSuccessful) {
                    _loginState.value = LoginState(isSuccess = true)
                } else {
                    _loginState.value = LoginState(error = "Login failed")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState(error = e.message)
            }
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            try {
                val response = apiService.forgotPassword(mapOf("email" to email))
                if (!response.isSuccessful) {
                    _loginState.value = _loginState.value.copy(error = "Password reset failed")
                }
            } catch (e: Exception) {
                _loginState.value = _loginState.value.copy(error = e.message)
            }
        }
    }
}


data class LoginState(
    val isLoading: Boolean = false, // Indicates if the registration is in progress
    val isSuccess: Boolean = false, // Indicates if the registration was successful
    val error: String? = null, // Stores an error message if registration fails
    val nameError: String? = null, // Stores a name validation error
    val emailError: String? = null, // Stores an email validation error
    val passwordError: String? = null // Stores a password validation error
)