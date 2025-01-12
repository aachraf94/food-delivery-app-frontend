package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class ProfileViewModel : ViewModel() {
    private val _profileState = MutableStateFlow<Result<User>?>(null)
    val profileState: StateFlow<Result<User>?> = _profileState

    fun fetchProfile(context: Context) {
        viewModelScope.launch {
            try {
                val preferencesHelper = PreferencesHelper(context)
                val token = preferencesHelper.getToken()

                if (token == null) {
                    _profileState.value = Result.failure(Exception("No token found"))
                    return@launch
                }

                val response = ServiceProvider.authService.getProfile("Bearer $token")

                if (response.isSuccessful && response.body()?.success == true) {
                    _profileState.value = Result.success(response.body()?.data!!)
                } else {
                    _profileState.value = Result.failure(Exception(response.body()?.message ?: "Failed to fetch profile"))
                }
            } catch (e: Exception) {
                _profileState.value = Result.failure(e)
            }
        }
    }
}