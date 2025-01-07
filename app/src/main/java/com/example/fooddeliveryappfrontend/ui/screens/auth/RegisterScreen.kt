package com.example.fooddeliveryappfrontend.ui.screens.auth

// RegisterScreen.kt

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.ui.navigation.Screen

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
    modifier: Modifier = Modifier
) {
    // State for the entire form
    var formState by remember { mutableStateOf(RegistrationFormState()) }
    var isLoading by remember { mutableStateOf(false) }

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

    // Main layout
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()), // Makes the form scrollable
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Email field
        OutlinedTextField(
            value = formState.email,
            onValueChange = {
                formState = formState.copy(email = it)
                if (formState.emailError != null) validateEmail()
            },
            label = { Text("Email") },
            isError = formState.emailError != null,
            supportingText = formState.emailError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )

        // Username field
        OutlinedTextField(
            value = formState.username,
            onValueChange = { formState = formState.copy(username = it) },
            label = { Text("Username") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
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
                .padding(bottom = 16.dp),
            singleLine = true
        )

        // Confirm Password field
        OutlinedTextField(
            value = formState.confirmPassword,
            onValueChange = {
                formState = formState.copy(confirmPassword = it)
                if (formState.confirmPasswordError != null) validateConfirmPassword()
            },
            label = { Text("Confirm Password") },
            visualTransformation = PasswordVisualTransformation(),
            isError = formState.confirmPasswordError != null,
            supportingText = formState.confirmPasswordError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )

        // Phone Number field
        OutlinedTextField(
            value = formState.phoneNumber,
            onValueChange = {
                formState = formState.copy(phoneNumber = it)
                if (formState.phoneError != null) validatePhoneNumber()
            },
            label = { Text("Phone Number") },
            isError = formState.phoneError != null,
            supportingText = formState.phoneError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )

        // Address field
        OutlinedTextField(
            value = formState.address,
            onValueChange = { formState = formState.copy(address = it) },
            label = { Text("Address") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            minLines = 2
        )

        // Register Button
        Button(
            onClick = {
                // Validate all fields
                val isEmailValid = validateEmail()
                val isPasswordValid = validatePassword()
                val isConfirmPasswordValid = validateConfirmPassword()
                val isPhoneValid = validatePhoneNumber()

                if (isEmailValid && isPasswordValid && isConfirmPasswordValid && isPhoneValid) {
                    isLoading = true
                    // TODO: Implement registration logic
                    // For now, navigate to home screen
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Register")
            }
        }

        // Already have account section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Already have an account?")
            TextButton(onClick = { navController.navigate(Screen.Login.route) }) {
                Text("Sign In")
            }
        }
    }
}



