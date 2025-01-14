package com.example.fooddeliveryappfrontend.ui.screens.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

//@Composable
//fun WelcomeScreen(navController: NavController) {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//    ) {
//        // Background image
//        Image(
//            painter = painterResource(id = R.drawable.backgound), // Replace with your background image name
//            contentDescription = null,
//            modifier = Modifier.fillMaxSize(),
//            contentScale = ContentScale.Crop
//        )
//
//        // Foreground content
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            Spacer(modifier = Modifier.weight(1f))
//
//            // App Title or Text
//            Text(
//                text = "Food for Everyone",
//                fontSize = 36.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color(0xFFFFC107) // Use the color matching your design
//            )
//
//            Spacer(modifier = Modifier.weight(1f))
//
//            // Get Started Button
//            Button(
//                onClick = {
//                    // Navigate to the next screen
//                    navController.navigate("home") // Replace "home" with your target route
//                },
//                modifier = Modifier
//                    .fillMaxWidth(0.8f)
//                    .height(48.dp),
//                shape = RoundedCornerShape(24.dp)
//            ) {
//                Text(
//                    text = "Get Started",
//                    fontSize = 18.sp,
//                    fontWeight = FontWeight.Bold
//                )
//            }
//        }
//    }
//}
