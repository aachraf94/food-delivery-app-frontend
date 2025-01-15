package com.example.fooddeliveryappfrontend.ui.screens.auth

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.R
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.ui.theme.CustomYellow
import com.example.fooddeliveryappfrontend.viewModels.LoginViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bumptech.glide.load.engine.Resource
import com.example.fooddeliveryappfrontend.ui.screens.profile.ChangePasswordButton
import kotlinx.coroutines.launch


@Composable
fun LoginScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false)}
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scaffoldState = rememberScaffoldState()
    val coroutineScope = rememberCoroutineScope()

    var showForgotPasswordDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {

   }

    if (showForgotPasswordDialog) {
        ForgotPasswordDialog(
            email = email,
            onConfirm = {
                coroutineScope.launch {
                    isLoading = true
                    errorMessage = null

                    val success = viewModel.requestPasswordReset(email)
                    if (success) {
                        // Show success message
                        errorMessage = "If an account exists with this email, a new password will be sent."
                        showForgotPasswordDialog = false
                    } else {
                        errorMessage = "Failed to request password reset. Please try again."
                    }
                    isLoading = false
                }
            },
            onDismiss = { showForgotPasswordDialog = false }
        )
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome Back",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            singleLine = true
        )

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }


        Button(
            onClick = {
                coroutineScope.launch {
                    try {
                        isLoading = true
                        errorMessage = null

                        if (email.isBlank() || password.isBlank()) {
                           errorMessage = "Email and password cannot be empty"
                           return@launch
                        }

                        val loginSuccess = viewModel.login(email, password)
                        Log.d("LoginScreen", "Login attempt result: $loginSuccess")

                        if (loginSuccess) {

                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        } else {
                            errorMessage = "Login failed. Please check your credentials."
                        }
                    } catch (e: Exception) {
                        Log.e("LoginScreen", "Login error", e)
                        errorMessage = "An error occurred: ${e.message}"
                    } finally {
                        isLoading = false
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = CustomYellow, // Updated line
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                )
            } else {
                Text("Login")
            }
        }



        TextButton(
            onClick = { navController.navigate(Screen.ForgotPassword.route) },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Forgot Password?")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Don't have an account?")
            TextButton(onClick = { navController.navigate(Screen.Register.route) }) {
                Text("Sign Up")
            }
        }

        ChangePasswordButton(
            text = "Forgot Password?",
            onClick = {
                if (email.isBlank()) {
                    errorMessage = "Please enter your email address"
                } else {
                    showForgotPasswordDialog = true
                }
            }
        )

        // Google Sign In Button
        OutlinedButton(
            onClick = { /* TODO: Implement Google Sign In */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .height(50.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = "Google Icon",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Continue with Google")
        }
    }
}