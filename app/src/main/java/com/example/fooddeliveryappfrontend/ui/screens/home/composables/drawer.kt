package com.example.fooddeliveryappfrontend.ui.screens.home.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import androidx.navigation.NavController


//@Composable
//fun NavigationDrawer(
//    drawerState: DrawerState,
//    scope: CoroutineScope,
//    navController: NavController
//) {
//    ModalNavigationDrawer(
//        drawerState = drawerState,
//        drawerContent = {
//            ModalDrawerSheet(
//                modifier = Modifier
//                    .background(color = Color(0xFFFFD600))
//                    .fillMaxHeight()
//                    .padding(vertical = 16.dp)
//            ) {
//                // App Title
//                Text(
//                    text = "Food Delivery",
//                    modifier = Modifier
//                        .padding(start = 16.dp, bottom = 32.dp),
//                    style = MaterialTheme.typography.headlineMedium,
//                    color = Color.Black
//                )
//
//                // Orders Item
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable {
//                            scope.launch {
//                                drawerState.close()
//                                // navController.navigate(Screen.Orders.route)
//                            }
//                        }
//                        .padding(horizontal = 16.dp, vertical = 12.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.List,
//                        contentDescription = "Orders",
//                        tint = Color.Black
//                    )
//                    Spacer(modifier = Modifier.width(16.dp))
//                    Text(
//                        text = "Orders",
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = Color.Black
//                    )
//                }
//
//                // Settings Item
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable {
//                            scope.launch {
//                                drawerState.close()
//                                // navController.navigate(Screen.Settings.route)
//                            }
//                        }
//                        .padding(horizontal = 16.dp, vertical = 12.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.Settings,
//                        contentDescription = "Settings",
//                        tint = Color.Black
//                    )
//                    Spacer(modifier = Modifier.width(16.dp))
//                    Text(
//                        text = "Settings",
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = Color.Black
//                    )
//                }
//
//                // Logout Item
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable {
//                            scope.launch {
//                                drawerState.close()
//                                // Handle logout
//                            }
//                        }
//                        .padding(horizontal = 16.dp, vertical = 12.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.ExitToApp,
//                        contentDescription = "Logout",
//                        tint = Color.Black
//                    )
//                    Spacer(modifier = Modifier.width(16.dp))
//                    Text(
//                        text = "Logout",
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = Color.Black
//                    )
//                }
//            }
//        }
//    )
//}
