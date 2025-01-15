package com.example.fooddeliveryappfrontend.ui.screens.profile

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.fooddeliveryappfrontend.data.local.PreferencesManager
import com.example.fooddeliveryappfrontend.ui.theme.CustomYellow
import com.example.fooddeliveryappfrontend.viewModels.ProfileViewModel
import androidx.lifecycle.viewModelScope

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel
) {
    val context = LocalContext.current
    val profileState by viewModel.profileState.collectAsState()
    var isEditing = remember { mutableStateOf(false) }
    var profileImage = remember { mutableStateOf<Uri?>(null) }
    var email = remember { mutableStateOf("") }
    var username = remember { mutableStateOf("") }
    var phoneNumber = remember { mutableStateOf("") }
    var address = remember { mutableStateOf("") }
    val updateState by viewModel.updateState.collectAsState()


    // Fetch profile data when screen is created
    LaunchedEffect(Unit) {
        viewModel.fetchProfile(context)
    }

    // Update UI state when profile data is received
    LaunchedEffect(profileState) {
        profileState?.onSuccess { user ->
            email.value = user.email
            username.value = user.userName  // Changed from username to userName to match your data class
            phoneNumber.value = user.phone ?: ""  // Changed from phoneNumber to phone
//            address.value = user.deliveryAddresses.firstOrNull()?.fullAddress ?: ""  // Using the first delivery address
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileImage.value = uri
    }

    Scaffold { paddingValues ->

        when {
            profileState == null -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
            }
            profileState?.isFailure == true -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "Error: ${profileState?.exceptionOrNull()?.message}",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            else ->{
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Profile Image
                    Box(
                        modifier = Modifier
                            .padding(vertical = 16.dp)
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                if (isEditing.value) {
                                    imagePickerLauncher.launch("image/*")
                                }
                            }
                    ) {
                        if (profileImage.value != null) {
                            AsyncImage(
                                model = profileImage.value,
                                contentDescription = "Profile Picture",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Add Profile Picture",
                                modifier = Modifier
                                    .size(48.dp)
                                    .align(Alignment.Center),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (isEditing.value) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit Profile Picture",
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .background(
                                        MaterialTheme.colorScheme.primary,
                                        CircleShape
                                    )
                                    .padding(4.dp),
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Profile Fields
                    OutlinedTextField(
                        value = email.value,
                        onValueChange = { if (isEditing.value) email.value = it },
                        label = { Text("Email Address") },
                        enabled = isEditing.value,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    )

                    OutlinedTextField(
                        value = username.value,
                        onValueChange = { if (isEditing.value) username.value = it },
                        label = { Text("Username") },
                        enabled = isEditing.value,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    )

                    OutlinedTextField(
                        value = phoneNumber.value,
                        onValueChange = { if (isEditing.value) phoneNumber.value = it },
                        label = { Text("Phone Number") },
                        enabled = isEditing.value,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    )

                    OutlinedTextField(
                        value = address.value,
                        onValueChange = { if (isEditing.value) address.value = it },
                        label = { Text("Address") },
                        enabled = isEditing.value,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp)
                    )


                    ChangePasswordButton(
                        text = "Change password?",
                        onClick = {
                            navController.navigate(Screen.ResetPassword.route)
                        }
                    )

                    Button(
                        onClick = {
                            if (isEditing.value) {
                                // Save changes
                                viewModel.updateProfile(
                                    context,
                                    username.value,
                                    phoneNumber.value,
                                    profileImage.value
                                )
                                isEditing.value = false
                            } else {
                                // Enter edit mode
                                isEditing.value = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(if (isEditing.value) "Save" else "Update Profile")
                    }
                }

            }            }

    }
}


// Update Screen.kt to include new routes
sealed class Screen(val route: String) {
    // ... existing routes ...
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
    object ResetPassword : Screen("reset_password")
}

@Composable
fun ChangePasswordButton(onClick: () -> Unit, text: String) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = Color.Red,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}