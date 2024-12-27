import com.example.fooddeliveryappfrontend.data.model.User
import com.example.fooddeliveryappfrontend.data.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    // MutableStateFlow to hold the UI state
    private val _registerState = MutableStateFlow(RegisterState())
    val registerState = _registerState.asStateFlow()

    /**
     * Function to register a user with the given name, email, and password.
     * Updates the state based on success or failure of the operation.
     */
    fun register(name: String, email: String, password: String) {
        // Launching a coroutine in the ViewModel scope
        viewModelScope.launch {
            // Update the UI state to indicate loading
            _registerState.value = _registerState.value.copy(isLoading = true)

            // Creating a User object
            val user = User(name = name, email = email)

            // Attempt to register the user via the repository
            userRepository.registerUser(email, password, user)
                .onSuccess {
                    // Update the UI state to indicate success
                    _registerState.value = RegisterState(isSuccess = true)
                }
                .onFailure { error ->
                    // Update the UI state to indicate failure with an error message
                    _registerState.value = RegisterState(error = error.message)
                }
        }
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
