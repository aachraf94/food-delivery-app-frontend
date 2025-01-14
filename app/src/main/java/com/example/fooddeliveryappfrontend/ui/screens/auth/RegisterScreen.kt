package com.example.fooddeliveryappfrontend.ui.screens.auth

// RegisterScreen.kt

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.data.api.RegisterRequest
import com.example.fooddeliveryappfrontend.data.api.RegistrationState
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.viewModels.RegisterViewModel
import kotlinx.coroutines.delay

// Data class to hold form state
data class RegistrationFormState(
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    // Error states for each field
    val emailError: String? = null,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val phoneError: String? = null,
    val addressError: String? = null
)


@Composable
fun RegisterScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel
) {
    var isLoading by remember { mutableStateOf(false) }
    var formState by remember { mutableStateOf(RegistrationFormState()) }
    val registrationState by viewModel.registrationState.collectAsState()
    val context = LocalContext.current

    // Validation functions
    fun validateEmail(): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
        return if (formState.email.isEmpty()) {
            formState = formState.copy(emailError = "Email cannot be empty")
            false
        } else if (!formState.email.matches(emailPattern.toRegex())) {
            formState = formState.copy(emailError = "Invalid email format")
            false
        } else {
            formState = formState.copy(emailError = null)
            true
        }
    }

    fun validatePassword(): Boolean {
        return if (formState.password.length < 8) {
            formState = formState.copy(passwordError = "Password must be at least 8 characters")
            false
        } else {
            formState = formState.copy(passwordError = null)
            true
        }
    }

    fun validateConfirmPassword(): Boolean {
        return if (formState.password != formState.confirmPassword) {
            formState = formState.copy(confirmPasswordError = "Passwords do not match")
            false
        } else {
            formState = formState.copy(confirmPasswordError = null)
            true
        }
    }

    fun validatePhoneNumber(): Boolean {
        val phonePattern = "^[+]?[0-9]{10,13}$"
        return if (!formState.phoneNumber.matches(phonePattern.toRegex())) {
            formState = formState.copy(phoneError = "Invalid phone number")
            false
        } else {
            formState = formState.copy(phoneError = null)
            true
        }
    }

    val onRegisterClick = {
        val isEmailValid = validateEmail()
        val isPasswordValid = validatePassword()
        val isConfirmPasswordValid = validateConfirmPassword()
        val isPhoneValid = validatePhoneNumber()

        if (isEmailValid && isPasswordValid && isConfirmPasswordValid && isPhoneValid) {
            Log.d("RegisterScreen", "Attempting registration with email: ${formState.email}")
            viewModel.register(
                RegisterRequest(
                    email = formState.email,
                    userName = formState.username,
                    password = formState.password,
                    phone = formState.phoneNumber.takeIf { it.isNotBlank() },
                    address = formState.address.takeIf { it.isNotBlank() }
                )
            )
        }
    }

    // Registration state observer
    LaunchedEffect(registrationState) {
        when (registrationState) {
            is RegistrationState.Success -> {
                val message = (registrationState as RegistrationState.Success).message
                Log.d("RegisterScreen", "Registration success: $message")
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                delay(1000)
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Register.route) { inclusive = true }
                }
            }
            is RegistrationState.Error -> {
                val error = (registrationState as RegistrationState.Error).message
                Log.e("RegisterScreen", "Registration error: $error")
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
            is RegistrationState.Loading -> {
                Log.d("RegisterScreen", "Registration loading...")
            }
            else -> {}
        }
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Email field
        OutlinedTextField(
            value = formState.email,
            onValueChange = {
                formState = formState.copy(email = it)
                if (formState.emailError != null) validateEmail()
            },
            label = { Text("Email address") },
            isError = formState.emailError != null,
            supportingText = formState.emailError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Username field
        OutlinedTextField(
            value = formState.username,
            onValueChange = { formState = formState.copy(username = it) },
            label = { Text("User name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Password field
        OutlinedTextField(
            value = formState.password,
            onValueChange = {
                formState = formState.copy(password = it)
                if (formState.passwordError != null) validatePassword()
            },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            isError = formState.passwordError != null,
            supportingText = formState.passwordError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Confirm Password field
        OutlinedTextField(
            value = formState.confirmPassword,
            onValueChange = {
                formState = formState.copy(confirmPassword = it)
                if (formState.confirmPasswordError != null) validateConfirmPassword()
            },
            label = { Text("Confirm password") },
            visualTransformation = PasswordVisualTransformation(),
            isError = formState.confirmPasswordError != null,
            supportingText = formState.confirmPasswordError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Phone Number field
        OutlinedTextField(
            value = formState.phoneNumber,
            onValueChange = {
                formState = formState.copy(phoneNumber = it)
                if (formState.phoneError != null) validatePhoneNumber()
            },
            label = { Text("Phone number") },
            isError = formState.phoneError != null,
            supportingText = formState.phoneError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        // Address field
//        OutlinedTextField(
//            value = formState.address,
//            onValueChange = { formState = formState.copy(address = it) },
//            label = { Text("Primary address") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 20.dp),
//            shape = RoundedCornerShape(12.dp),
//            minLines = 2
//        )


        // Register Button
        Button(
            onClick = onRegisterClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = registrationState !is RegistrationState.Loading,
            shape = RoundedCornerShape(12.dp)
        ) {
            if (registrationState is RegistrationState.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Sign up")
            }
        }

        // Already have an account section
        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Already have an account? ", color = MaterialTheme.colorScheme.onBackground)
            TextButton(onClick = { navController.navigate(Screen.Login.route) }) {
                Text("Sign in", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}




//// Google Sign-Up Button
//Button(
//onClick = { /* TODO: Add Google Sign-Up logic */ },
//modifier = Modifier
//.fillMaxWidth()
//.padding(bottom = 12.dp),
//colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
//shape = RoundedCornerShape(12.dp)
//) {
//    Text("Sign-up with Google", color = MaterialTheme.colorScheme.onSecondaryContainer)
//}


//@Composable
//fun RegisterScreen(
//    navController: NavController,
//    modifier: Modifier = Modifier
//) {
//    // State for the entire form
//    var formState by remember { mutableStateOf(RegistrationFormState()) }
//    var isLoading by remember { mutableStateOf(false) }
//
//    // Validation functions
//    fun validateEmail(): Boolean {
//        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
//        return if (formState.email.isEmpty()) {
//            formState = formState.copy(emailError = "Email cannot be empty")
//            false
//        } else if (!formState.email.matches(emailPattern.toRegex())) {
//            formState = formState.copy(emailError = "Invalid email format")
//            false
//        } else {
//            formState = formState.copy(emailError = null)
//            true
//        }
//    }
//
//    fun validatePassword(): Boolean {
//        return if (formState.password.length < 8) {
//            formState = formState.copy(passwordError = "Password must be at least 8 characters")
//            false
//        } else {
//            formState = formState.copy(passwordError = null)
//            true
//        }
//    }
//
//    fun validateConfirmPassword(): Boolean {
//        return if (formState.password != formState.confirmPassword) {
//            formState = formState.copy(confirmPasswordError = "Passwords do not match")
//            false
//        } else {
//            formState = formState.copy(confirmPasswordError = null)
//            true
//        }
//    }
//
//    fun validatePhoneNumber(): Boolean {
//        val phonePattern = "^[+]?[0-9]{10,13}$"
//        return if (!formState.phoneNumber.matches(phonePattern.toRegex())) {
//            formState = formState.copy(phoneError = "Invalid phone number")
//            false
//        } else {
//            formState = formState.copy(phoneError = null)
//            true
//        }
//    }
//
//    // Main layout
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp)
//            .verticalScroll(rememberScrollState()), // Makes the form scrollable
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = "Create Account",
//            style = MaterialTheme.typography.headlineMedium,
//            modifier = Modifier.padding(bottom = 32.dp)
//        )
//
//        // Email field
//        OutlinedTextField(
//            value = formState.email,
//            onValueChange = {
//                formState = formState.copy(email = it)
//                if (formState.emailError != null) validateEmail()
//            },
//            label = { Text("Email") },
//            isError = formState.emailError != null,
//            supportingText = formState.emailError?.let { { Text(it) } },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 16.dp),
//            singleLine = true
//        )
//
//        // Username field
//        OutlinedTextField(
//            value = formState.username,
//            onValueChange = { formState = formState.copy(username = it) },
//            label = { Text("Username") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 16.dp),
//            singleLine = true
//        )
//
//        // Password field
//        OutlinedTextField(
//            value = formState.password,
//            onValueChange = {
//                formState = formState.copy(password = it)
//                if (formState.passwordError != null) validatePassword()
//            },
//            label = { Text("Password") },
//            visualTransformation = PasswordVisualTransformation(),
//            isError = formState.passwordError != null,
//            supportingText = formState.passwordError?.let { { Text(it) } },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 16.dp),
//            singleLine = true
//        )
//
//        // Confirm Password field
//        OutlinedTextField(
//            value = formState.confirmPassword,
//            onValueChange = {
//                formState = formState.copy(confirmPassword = it)
//                if (formState.confirmPasswordError != null) validateConfirmPassword()
//            },
//            label = { Text("Confirm Password") },
//            visualTransformation = PasswordVisualTransformation(),
//            isError = formState.confirmPasswordError != null,
//            supportingText = formState.confirmPasswordError?.let { { Text(it) } },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 16.dp),
//            singleLine = true
//        )
//
//        // Phone Number field
//        OutlinedTextField(
//            value = formState.phoneNumber,
//            onValueChange = {
//                formState = formState.copy(phoneNumber = it)
//                if (formState.phoneError != null) validatePhoneNumber()
//            },
//            label = { Text("Phone Number") },
//            isError = formState.phoneError != null,
//            supportingText = formState.phoneError?.let { { Text(it) } },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 16.dp),
//            singleLine = true
//        )
//
//        // Address field
//        OutlinedTextField(
//            value = formState.address,
//            onValueChange = { formState = formState.copy(address = it) },
//            label = { Text("Address") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(bottom = 24.dp),
//            minLines = 2
//        )
//
//        // Register Button
//        Button(
//            onClick = {
//                // Validate all fields
//                val isEmailValid = validateEmail()
//                val isPasswordValid = validatePassword()
//                val isConfirmPasswordValid = validateConfirmPassword()
//                val isPhoneValid = validatePhoneNumber()
//
//                if (isEmailValid && isPasswordValid && isConfirmPasswordValid && isPhoneValid) {
//                    isLoading = true
//                    // TODO: Implement registration logic
//                    // For now, navigate to home screen
//                    navController.navigate(Screen.Home.route) {
//                        popUpTo(Screen.Register.route) { inclusive = true }
//                    }
//                }
//            },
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
//                Text("Register")
//            }
//        }
//
//        // Already have account section
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 16.dp),
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text("Already have an account?")
//            TextButton(onClick = { navController.navigate(Screen.Login.route) }) {
//                Text("Sign In")
//            }
//        }
//    }
//}





