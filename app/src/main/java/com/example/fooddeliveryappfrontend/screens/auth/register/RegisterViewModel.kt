import com.example.fooddeliveryappfrontend.data.model.User
import com.example.fooddeliveryappfrontend.data.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryappfrontend.data.network.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val apiService: ApiService) : ViewModel() {
    private val _registerState = MutableStateFlow(RegisterState())
    val registerState = _registerState.asStateFlow()

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            try {
                _registerState.value = _registerState.value.copy(isLoading = true)

                val user = User(name = name, email = email)

                val response = apiService.register(user)
                if (response.isSuccessful) {
                    _registerState.value = RegisterState(isSuccess = true)
                } else {
                    _registerState.value =
                        RegisterState(
                            error = response.errorBody()?.string() ?: "Registration failed"
                        )
                }
            } catch (e: Exception) {
                _registerState.value = RegisterState(error = e.message)
            }
        }
    }

    fun validateInput(name: String, email: String, password: String): Boolean {
        var isValid = true
        val currentState = _registerState.value

        if (name.isBlank()) {
            _registerState.value = currentState.copy(nameError = "Name is required")
            isValid = false
        }

        if (!email.matches(Regex("[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"))) {
            _registerState.value = currentState.copy(emailError = "Invalid email format")
            isValid = false
        }

        if (password.length < 6) {
            _registerState.value =
                currentState.copy(passwordError = "Password must be at least 6 characters")
            isValid = false
        }

        return isValid
    }
}


/**
 * A data class representing the state of the registration screen.
 */
data class RegisterState(
    val isLoading: Boolean = false, // Indicates if the registration is in progress
    val isSuccess: Boolean = false, // Indicates if the registration was successful
    val error: String? = null, // Stores an error message if registration fails
    val nameError: String? = null, // Stores a name validation error
    val emailError: String? = null, // Stores an email validation error
    val passwordError: String? = null // Stores a password validation error
)
