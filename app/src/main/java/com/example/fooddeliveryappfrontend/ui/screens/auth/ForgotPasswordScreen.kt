//package com.example.fooddeliveryappfrontend.ui.screens.auth
//
//import androidx.compose.runtime.Composable
//
//
//// LoginScreen.kt
//package com.fooddelivery.ui.screens.auth
//
//import androidx.compose.runtime.*
//import androidx.compose.material3.*
//import kotlinx.coroutines.launch
//
//class LoginResult {
//    data class Success(val token: String, val user: User)
//    sealed class Error {
//        data class Network(val message: String) : Error()
//        data class Server(val code: Int, val message: String) : Error()
//        data class Authentication(val message: String) : Error()
//        object InvalidCredentials : Error()
//    }
//}
//
//@Composable
//fun LoginScreen(
//    navController: NavController,
//    modifier: Modifier = Modifier,
//    apiService: ApiService = RetrofitClient.apiService,
//    preferencesManager: SharedPreferencesManager
//) {
//    // State management
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var isLoading by remember { mutableStateOf(false) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//
//    // Coroutine scope for API calls
//    val scope = rememberCoroutineScope()
//
//    // Context for showing Toast messages
//    val context = LocalContext.current
//
//    // Validation functions
//    fun validateEmail(): Boolean {
//        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
//        return when {
//            email.isEmpty() -> {
//                errorMessage = "Email cannot be empty"
//                false
//            }
//            !email.matches(emailPattern.toRegex()) -> {
//                errorMessage = "Invalid email format"
//                false
//            }
//            else -> true
//        }
//    }
//
//    fun validatePassword(): Boolean {
//        return when {
//            password.isEmpty() -> {
//                errorMessage = "Password cannot be empty"
//                false
//            }
//            password.length < 8 -> {
//                errorMessage = "Password must be at least 8 characters"
//                false
//            }
//            else -> true
//        }
//    }
//
//    // Login handler
//    fun handleLogin() {
//        if (!validateEmail() || !validatePassword()) {
//            return
//        }
//
//        scope.launch {
//            try {
//                isLoading = true
//                errorMessage = null
//
//                // Create login request
//                val loginRequest = LoginRequest(
//                    email = email.trim(),
//                    password = password
//                )
//
//                // Make API call
//                val response = apiService.login(loginRequest)
//
//                when {
//                    response.isSuccessful -> {
//                        response.body()?.let { authResponse ->
//                            // Save auth token
//                            preferencesManager.saveAuthToken(authResponse.token)
//
//                            // Save user info if needed
//                            preferencesManager.saveUserInfo(authResponse.user)
//
//                            // Add token to API client headers
//                            RetrofitClient.updateAuthToken(authResponse.token)
//
//                            // Navigate to home screen
//                            navController.navigate(Screen.Home.route) {
//                                // Clear back stack so user can't go back to login
//                                popUpTo(Screen.Login.route) { inclusive = true }
//                            }
//                        } ?: run {
//                            errorMessage = "Invalid response from server"
//                        }
//                    }
//                    response.code() == 401 -> {
//                        errorMessage = "Invalid email or password"
//                    }
//                    response.code() == 429 -> {
//                        errorMessage = "Too many login attempts. Please try again later."
//                    }
//                    else -> {
//                        errorMessage = "Login failed: ${response.message()}"
//                    }
//                }
//            } catch (e: IOException) {
//                errorMessage = "Network error. Please check your connection."
//            } catch (e: Exception) {
//                errorMessage = "An unexpected error occurred"
//                Log.e("LoginScreen", "Login error", e)
//            } finally {
//                isLoading = false
//            }
//        }
//    }
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        // ... (previous UI code remains the same)
//
//        // Add error message display
//        errorMessage?.let {
//            Text(
//                text = it,
//                color = MaterialTheme.colorScheme.error,
//                style = MaterialTheme.typography.bodyMedium,
//                modifier = Modifier.padding(vertical = 8.dp)
//            )
//        }
//
//        Button(
//            onClick = { handleLogin() },
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(50.dp),
//            enabled = !isLoading
//        ) {
//            if (isLoading) {
//                CircularProgressIndicator(
//                    modifier = Modifier.size(24.dp),
//                    color = MaterialTheme.colorScheme.onPrimary
//                )
//            } else {
//                Text("Login")
//            }
//        }
//    }
//}