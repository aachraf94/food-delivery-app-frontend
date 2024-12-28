package com.example.fooddeliveryappfrontend.screens.auth.register

import RegisterViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.screens.auth.components.AuthTextField
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fooddeliveryappfrontend.data.repository.StaticUserRepository


@Composable
fun RegisterScreen(navController: NavController, viewModel: RegisterViewModel ) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val registerState by viewModel.registerState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Create Account", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        AuthTextField(
            value = name,
            onValueChange = { name = it },
            label = "Full Name",
            isError = registerState.nameError != null,
            errorMessage = registerState.nameError
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            isError = registerState.emailError != null,
            errorMessage = registerState.emailError
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            visualTransformation = PasswordVisualTransformation(),
            isError = registerState.passwordError != null,
            errorMessage = registerState.passwordError
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (viewModel.validateInput(name, email, password)) {
                    viewModel.register(name, email, password)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !registerState.isLoading // Disable button while loading
        ) { Text("Register") }

        if (registerState.isLoading) {
            CircularProgressIndicator()
        }
    }
}


/*@Composable
fun RegisterScreenForTesting(navController: NavController) {
    // Manually provide the StaticUserRepository
    val userRepository = StaticUserRepository()
    val registerViewModel = RegisterViewModel(userRepository)

    // Pass the ViewModel to your RegisterScreen composable
    RegisterScreen(navController = navController, viewModel = registerViewModel)
}*/


