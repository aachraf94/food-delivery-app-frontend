package com.example.fooddeliveryappfrontend.ui.screens.profile

import android.net.Uri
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.fooddeliveryappfrontend.ui.theme.CustomYellow


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var isEditing = remember { mutableStateOf(false) }
    var profileImage = remember { mutableStateOf<Uri?>(null) }
    var email = remember { mutableStateOf("user@example.com") }
    var username = remember { mutableStateOf("Username") }
    var phoneNumber = remember { mutableStateOf("+213 123456789") }
    var address = remember { mutableStateOf("123 Street Name, City") }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileImage.value = uri
    }

    Scaffold { paddingValues ->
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

            Button(
                onClick = { isEditing.value = !isEditing.value },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(if (isEditing.value) "Save" else "Update Profile")
            }
        }
    }
}


// Update Screen.kt to include new routes
sealed class Screen(val route: String) {
    // ... existing routes ...
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
}

// Update MainActivity.kt NavHost to include new screens
/*NavHost(
navController = navController,
startDestination = Screen.Login.route
) {
    // ... existing routes ...
    composable(Screen.Favorites.route) {
        MainScaffold(navController) { paddingValues ->
            // Favorites screen content
        }
    }
    composable(Screen.Profile.route) {
        ProfileScreen(navController = navController)
    }
}*/