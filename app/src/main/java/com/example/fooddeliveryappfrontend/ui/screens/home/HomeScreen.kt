package com.example.fooddeliveryappfrontend.ui.screens.home


import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.fooddeliveryappfrontend.R
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import kotlinx.coroutines.launch
import com.example.fooddeliveryappfrontend.model.Cuisine
import com.example.fooddeliveryappfrontend.model.MenuItem
import com.example.fooddeliveryappfrontend.ui.screens.home.composables.CuisineChip
import com.example.fooddeliveryappfrontend.ui.screens.home.composables.RestaurantSection
import com.example.fooddeliveryappfrontend.viewModels.FavoritesViewModel
import com.example.fooddeliveryappfrontend.viewModels.LoginViewModel
import com.example.fooddeliveryappfrontend.viewModels.RestaurantViewModel
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: RestaurantViewModel,
    context: Context,
    favoritesViewModel: FavoritesViewModel,
    loginViewModel: LoginViewModel
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCuisine by remember { mutableStateOf<String?>(null) }
    var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val restaurants by viewModel.restaurants.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Initialize LoginViewModel
    LaunchedEffect(Unit) {
        loginViewModel.init(context)
    }


    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier
                    .background(color = Color(0xFFFFD600))
                    .fillMaxHeight()
                    .padding(vertical = 16.dp)
            ) {
                // App Title
                Text(
                    text = "Food Delivery",
                    modifier = Modifier
                        .padding(start = 16.dp, bottom = 32.dp),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.Black
                )

                // Orders Item
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            scope.launch {
                                drawerState.close()
                                // here I should be able to navigate to the order screen
                                navController.navigate(Screen.Orders.route)
                            }
                        }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = "Orders",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Orders",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Black
                    )
                }

                // Settings Item
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            scope.launch {
                                drawerState.close()
                                // navController.navigate(Screen.Settings.route)
                            }
                        }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Settings",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Black
                    )
                }

                // Logout Item
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            scope.launch {
                                drawerState.close()
                                // Clear the token
                                loginViewModel.clearToken()
                                // Navigate to login screen
                                navController.navigate(Screen.Login.route) {
                                    // Clear the back stack so user can't go back
                                    popUpTo(navController.graph.id) {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Logout",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Logout",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Black
                    )
                }
            }
        }
    ) {
        //home screen body
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp), // Match the default TopAppBar height
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo), // Replace with your PNG resource
                                contentDescription = "App Logo",
                                modifier = Modifier
                                    .fillMaxWidth(), // Fill the entire width
                                contentScale = ContentScale.FillWidth // Scale the image to fill the width
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate(Screen.Cart.route) }) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { newQuery ->
                        searchQuery = newQuery
                        scope.launch {
                            delay(300) // Debounce delay
                            viewModel.updateSearchQuery(newQuery)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    placeholder = { Text("Search restaurants...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                )

                Text(
                    text = "Cuisine Types",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(Cuisine.values()) { cuisine ->
                        CuisineChip(
                            cuisine = cuisine,
                            isSelected = viewModel.selectedCuisine.collectAsState().value == cuisine,
                            onSelect = { viewModel.updateSelectedCuisine(cuisine) }
                        )
                    }
                }

                LaunchedEffect(Unit) {
                    viewModel.init(context = context)
                    viewModel.fetchRestaurants()
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    when {
                        isLoading -> {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                        error != null -> {
                            Text(
                                text = error ?: "Unknown error",
                                color = Color.Red,
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .padding(16.dp)
                            )
                        }
                        else -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(vertical = 16.dp)
                            ) {
                                items(restaurants) { restaurant ->
                                    RestaurantSection(
                                        favoritesViewModel = favoritesViewModel,
                                        title = restaurant.name,
                                        items = restaurant.menuItems.flatMap { category ->
                                            category.foods.map { food ->
                                                MenuItem(
                                                    id = food.id.toString(),
                                                    name = food.name,
                                                    price = food.price,
                                                    imageUrl = food.photo, // Add the photo URL here
                                                    description = food.description,
                                                    rating = 0.0f,
                                                    isFavorite = false
                                                )
                                            }
                                        },
                                        onViewAll = {
                                            navController.navigate("restaurant/${restaurant.id}")
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

        }

    }

}


