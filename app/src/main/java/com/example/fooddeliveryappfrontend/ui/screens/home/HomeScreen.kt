package com.example.fooddeliveryappfrontend.ui.screens.home

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
//import coil.compose.AsyncImage
import androidx.compose.ui.Alignment
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import kotlinx.coroutines.launch
import androidx.compose.material3.Surface


// Data classes for UI state
data class Restaurant(
    val id: String,
    val name: String,
    val cuisineType: String,
    val menuItems: List<MenuItem>
)

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String
)

data class CuisineType(
    val id: String,
    val name: String
)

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
            CuisineType("1", "Algerian"),
            CuisineType("2", "French"),
            CuisineType("3", "Indian"),
            CuisineType("4", "Mssila")
        )
    }

    val restaurants = remember {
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
    }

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
                    modifier = Modifier.padding(vertical = 8.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(cuisineTypes) { cuisine ->
                        FilterChip(
                            selected = selectedCuisine == cuisine.id,
                            onClick = {
                                selectedCuisine = if (selectedCuisine == cuisine.id) null else cuisine.id
                            },
                            label = { Text(cuisine.name) }
                        )
                    }
                }

                // Restaurant Sections
                LazyColumn {
                    val filteredRestaurants = restaurants.filter {
                        (selectedCuisine == null || it.cuisineType == selectedCuisine) &&
                                (searchQuery.isEmpty() || it.name.contains(searchQuery, ignoreCase = true))
                    }

                    items(filteredRestaurants) { restaurant ->
                        RestaurantSection(
                            restaurant = restaurant,
                            onMenuItemClick = { menuItem ->
                                // Handle menu item click
                            }
                        )
                    }
                }
            }
        }
    }
}


/*@Composable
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
            cuisine.icon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    tint = if (isSelected) Color.White else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = cuisine.name,
                color = if (isSelected) Color.White else Color.Black,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
*/

@Composable
fun RestaurantSection(
    restaurant: Restaurant,
    onMenuItemClick: (MenuItem) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text(
            text = restaurant.name,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(restaurant.menuItems) { menuItem ->
                MenuItemCard(
                    menuItem = menuItem,
                    onClick = { onMenuItemClick(menuItem) }
                )
            }
        }
    }
}

@Composable
fun MenuItemCard(
    menuItem: MenuItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable(onClick = onClick)
    ) {
        Column {
//            AsyncImage(
//                model = menuItem.imageUrl,
//                contentDescription = null,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(150.dp),
//                contentScale = ContentScale.Crop
//            )

            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = menuItem.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "$${menuItem.price}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}