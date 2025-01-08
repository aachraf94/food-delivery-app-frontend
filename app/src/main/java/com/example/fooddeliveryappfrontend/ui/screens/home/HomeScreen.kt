package com.example.fooddeliveryappfrontend.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.ui.graphics.Color
//import coil.compose.AsyncImage
import androidx.compose.ui.Alignment
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import kotlinx.coroutines.launch
import androidx.compose.material3.Surface
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow


// Data classes for UI state
data class Restaurant(
    val id: String,
    val name: String,
    val cuisineType: String,
    val menuItems: List<MenuItem>,
    val viewAllRoute: String
)

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val rating: Double,
    val isFavorite: Boolean = false
)

data class CuisineType(
    val id: String,
    val name: String
)

@Composable
fun CuisineChip(
    cuisine: CuisineType,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Surface(
        modifier = Modifier.height(36.dp),
        shape = RoundedCornerShape(18.dp),
        color = if (isSelected) Color(0xFFFF4B4B) else MaterialTheme.colorScheme.surface,
        border = if (!isSelected) BorderStroke(1.dp, Color.LightGray) else null,
        onClick = onSelect
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                text = cuisine.name,
                color = if (isSelected) Color.White else Color.Black,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}


@Composable
fun RestaurantSection(
    title: String,
    items: List<MenuItem>,
    onViewAll: () -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
            TextButton(onClick = onViewAll) {
                Text("View all")
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { item ->
                MenuItemCard(item)
            }
        }
    }
}


@Composable
fun MenuItemCard(
    menuItem: MenuItem
) {
    Card(
        modifier = Modifier
            .size(160.dp)
            .clip(RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEB3B))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Favorite Icon
            IconButton(
                onClick = { /* Toggle favorite */ },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = if (menuItem.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (menuItem.isFavorite) Color.Red else Color.Black
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Food Image Placeholder
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.White, CircleShape)
                        .align(Alignment.CenterHorizontally)
                )

                Column {
                    Text(
                        text = menuItem.name,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = menuItem.rating.toString(),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFD700),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = "${menuItem.price.toInt()} DA",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCuisine by remember { mutableStateOf<String?>(null) }
    var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Sample data
    val cuisineTypes = remember {
        listOf(
            CuisineType("0", "All"),
            CuisineType("1", "Algerian Cuisine"),
            CuisineType("2", "Tacos")
        )
    }

    //var selectedCuisine by remember { mutableStateOf("0") } // Default to "All"

    /*val restaurants = remember {
        listOf(
            Restaurant(
                "1",
                "Sparta Food",
                "Algerian",
                listOf(
                    MenuItem("1", "Couscous", 12.99, "/api/placeholder/200/200"),
                    MenuItem("2", "Rechta", 10.99, "/api/placeholder/200/200"),
                    // Add more menu items
                )
            ),
            Restaurant(
                "1",
                "Sparta Food",
                "Algerian",
                listOf(
                    MenuItem("1", "Couscous", 12.99, "/api/placeholder/200/200"),
                    MenuItem("2", "Rechta", 10.99, "/api/placeholder/200/200"),
                    // Add more menu items
                )
            ),
            Restaurant(
                "1",
                "Sparta Food",
                "Algerian",
                listOf(
                    MenuItem("1", "Couscous", 12.99, "/api/placeholder/200/200"),
                    MenuItem("2", "Rechta", 10.99, "/api/placeholder/200/200"),
                    // Add more menu items
                )
            ),

        )
    }*/

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    "Food Delivery",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.headlineMedium
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("Orders") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                           // navController.navigate(Screen.Orders.route)
                        }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    label = { Text("Settings") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            //navController.navigate(Screen.Settings.route)
                        }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                    label = { Text("Logout") },
                    selected = false,
                    onClick = {
                        // Handle logout
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { },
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
                    onValueChange = { searchQuery = it },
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
                // Cuisine Types
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(cuisineTypes) { cuisine ->

                        CuisineChip(
                            cuisine = cuisine,
                            isSelected = selectedCuisine == cuisine.id,
                            onSelect = { selectedCuisine = cuisine.id }
                        )
//                        FilterChip(
//                            selected = selectedCuisine == cuisine.id,
//                            onClick = {
//                                selectedCuisine = if (selectedCuisine == cuisine.id) null else cuisine.id
//                            },
//                            label = { Text(cuisine.name) }
//                        )
                    }
                }

                // Restaurant Sections
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    // Street Tacos Restaurants Section
                    item {
                        RestaurantSection(
                            title = "Street Tacos Restaurants",
                            items = listOf(
                                MenuItem("1", "Mega pizza", 1000.0, "", 4.5),
                                MenuItem("2", "Tacos", 500.0, "", 4.5)
                            ),
                            onViewAll = { /* Handle view all */ }
                        )
                    }

                    // Sparta Fastfood Section
                    item {
                        RestaurantSection(
                            title = "Sparta Fastfood",
                            items = listOf(
                                MenuItem("3", "Mega pizza", 1000.0, "", 4.5),
                                MenuItem("4", "Tacos", 500.0, "", 4.5)
                            ),
                            onViewAll = { /* Handle view all */ }
                        )
                    }
                }
            }
        }

    }

}


