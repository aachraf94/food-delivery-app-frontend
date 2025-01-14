package com.example.fooddeliveryappfrontend.viewModels

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.api.ChangePasswordRequest
import com.example.fooddeliveryappfrontend.data.api.ServiceProvider
import com.example.fooddeliveryappfrontend.data.local.PreferencesHelper
import com.example.fooddeliveryappfrontend.data.local.PreferencesManager
import com.example.fooddeliveryappfrontend.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class ProfileViewModel : ViewModel() {
    private val _profileState = MutableStateFlow<Result<User>?>(null)
    val profileState: StateFlow<Result<User>?> = _profileState
    private val _updateState = MutableStateFlow<Result<User>?>(null)
    val updateState: StateFlow<Result<User>?> = _updateState
    private val _passwordUpdateState = MutableStateFlow<Result<String>?>(null)
    val passwordUpdateState: StateFlow<Result<String>?> = _passwordUpdateState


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

    fun updateProfile(
        context: Context,
        username: String,
        phone: String,
        profilePictureUri: Uri?
    ) {
        viewModelScope.launch {
            try {
                val preferencesHelper = PreferencesHelper(context)
                val token = preferencesHelper.getToken()

                if (token == null) {
                    _updateState.value = Result.failure(Exception("No token found"))
                    return@launch
                }

                // Save profile picture URI to SharedPreferences
                if (profilePictureUri != null) {
                    preferencesHelper.saveProfilePictureUri(profilePictureUri.toString())
                }

                // Prepare update data
                val updateData = mutableMapOf<String, String>()
                updateData["userName"] = username
                updateData["phone"] = phone

                // Make API call to update profile
                val response = ServiceProvider.authService.updateProfile(
                    "Bearer $token",
                    updateData
                )

                if (response.isSuccessful && response.body()?.success == true) {
                    _updateState.value = Result.success(response.body()?.data!!)
                    // Refresh profile data
                    fetchProfile(context)
                } else {
                    _updateState.value = Result.failure(
                        Exception(response.body()?.message ?: "Failed to update profile")
                    )
                }
            } catch (e: Exception) {
                _updateState.value = Result.failure(e)
            }
        }
    }

    fun changePassword(
        context: Context,
        currentPassword: String,
        newPassword: String,
        confirmPassword: String
    ) {
        viewModelScope.launch {
            try {
                // Validate passwords
                when {
                    newPassword.length < 8 -> {
                        _passwordUpdateState.value = Result.failure(
                            Exception("Password must be at least 8 characters long")
                        )
                        return@launch
                    }
                    !newPassword.matches(Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) -> {
                        _passwordUpdateState.value = Result.failure(
                            Exception("Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character")
                        )
                        return@launch
                    }
                    newPassword != confirmPassword -> {
                        _passwordUpdateState.value = Result.failure(
                            Exception("New passwords do not match")
                        )
                        return@launch
                    }
                }
                // Use PreferencesManager instead of direct PreferencesHelper instantiation
                val token = PreferencesManager.getInstance(context).getToken()

                if (token == null) {
                    _passwordUpdateState.value = Result.failure(Exception("No token found"))
                    return@launch
                }

                val response = ServiceProvider.authService.changePassword(
                    "Bearer $token",
                    ChangePasswordRequest(currentPassword, newPassword)
                )

                if (response.isSuccessful && response.body()?.success == true) {
                    _passwordUpdateState.value = Result.success("Password updated successfully")
                } else {
                    _passwordUpdateState.value = Result.failure(
                        Exception(response.body()?.message ?: "Failed to update password")
                    )
                }
            } catch (e: Exception) {
                _passwordUpdateState.value = Result.failure(e)
            }
        }
    }
}