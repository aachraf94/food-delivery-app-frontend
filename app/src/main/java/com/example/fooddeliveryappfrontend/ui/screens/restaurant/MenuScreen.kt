package com.example.fooddeliveryappfrontend.ui.screens.restaurant
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.fooddeliveryappfrontend.model.Category
import com.example.fooddeliveryappfrontend.model.Food
import com.example.fooddeliveryappfrontend.model.MenuItem
import com.example.fooddeliveryappfrontend.model.Restaurant
import com.example.fooddeliveryappfrontend.viewModels.RestaurantViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    navController: NavController,
    viewModel: RestaurantViewModel,
    cartViewModel: CartViewModel,
    restaurantId: String
) {
    val selectedRestaurant by viewModel.selectedRestaurant.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(restaurantId) {
        viewModel.selectRestaurant(restaurantId.toInt())
    }

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            selectedRestaurant == null -> {
                if (error != null) {
                    Text(
                        text = error ?: "Unknown error",
                        color = Color.Red,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF8F8F8))
                ) {
                    TopAppBar(
                        title = { Text(selectedRestaurant!!.name) },
                        navigationIcon = {
                            IconButton(onClick = { navController.navigateUp() }) {
                                Icon(Icons.Default.ArrowBack, "Back")
                            }
                        }
                    )

                    LazyColumn {
                        item {
                            RestaurantInfoCard(restaurant = selectedRestaurant!!)
                        }

                        item {
                            Text(
                                text = "Menu",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(16.dp)
                            )
                        }

                        items(selectedRestaurant!!.menuItems) { category ->
                            CategorySection(category = category, viewModel = cartViewModel, restaurant = selectedRestaurant!!)
                        }

                        item {
                            Spacer(modifier = Modifier.height(16.dp))
                            Divider(modifier = Modifier.padding(horizontal = 16.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                        }

                        // Add the reviews section using the reviews from the selected restaurant
                        item {
                            selectedRestaurant?.reviews?.let { reviews ->
                                ReviewsSection(reviews = reviews)
                            } ?: run {
                                Text(
                                    text = "No reviews available",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun CategorySection(category: Category, viewModel: CartViewModel, restaurant: Restaurant) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = category.name,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        category.foods.forEach { food ->
            FoodItem(food = food,restaurant = restaurant, cartViewModel = viewModel )
        }
    }
}



@Composable
fun FoodItem(
    food: Food,
    restaurant: Restaurant,
    cartViewModel: CartViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = food.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = food.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Text(
                    text = "${food.price} DZD",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            IconButton(
                onClick = { cartViewModel.addToCart(restaurant, food) }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add to cart")
            }
        }
    }
}


// Update the InfoCard to match your Restaurant model
@Composable
fun RestaurantInfoCard(restaurant: Restaurant) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = restaurant.name,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            InfoItemEnhanced(
                icon = Icons.Default.LocationOn,
                label = "Address",
                value = restaurant.address
            )

//            InfoItemEnhanced(
//                icon = Icons.Default.Schedule,
//                label = "Opening Hours",
//                value = "Every day from ${restaurant.openingHours} to ${restaurant.closingHours}"
//            )

            InfoItemEnhanced(
                icon = Icons.Default.Timer,
                label = "Delivery Time",
                value = restaurant.deliveryTime.toString()
            )

            InfoItemEnhanced(
                icon = Icons.Default.Payments,
                label = "Delivery Fees",
                value = "${restaurant.deliveryFees.toInt()} DZD"
            )

            InfoItemEnhanced(
                icon = Icons.Default.Star,
                label = "Rating",
                value = restaurant.rating.toString()
            )
        }
    }
}

@Composable
fun InfoItemEnhanced(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(32.dp),
            shape = CircleShape,
            color = Color(0xFFFFEB3B).copy(alpha = 0.2f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .padding(8.dp),
                tint = Color(0xFFFFB300)
            )
        }

        Column(
            modifier = Modifier
                .padding(start = 12.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}


//// Update MenuItemCard to match your MenuItem model
//@Composable
//fun EnhancedMenuItemCard(
//    menuItem: MenuItem,
//    onAddToCart: () -> Unit = {}
//) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.Top
//        ) {
//            Column(
//                modifier = Modifier
//                    .weight(1f)
//                    .padding(end = 16.dp)
//            ) {
//                Text(
//                    text = menuItem.name,
//                    style = MaterialTheme.typography.titleMedium,
//                    fontWeight = FontWeight.Bold
//                )
//
//                menuItem.description?.let { description ->
//                    Text(
//                        text = description,
//                        style = MaterialTheme.typography.bodyMedium,
//                        color = Color.Gray,
//                        modifier = Modifier.padding(vertical = 4.dp)
//                    )
//                }
//
//                Text(
//                    text = "${menuItem.price.toInt()} DZD",
//                    style = MaterialTheme.typography.titleMedium,
//                    color = MaterialTheme.colorScheme.primary,
//                    fontWeight = FontWeight.Bold
//                )
//            }
//
//            menuItem.imageUrl?.let { imageUrl ->
//                AsyncImage(
//                    model = imageUrl,
//                    contentDescription = menuItem.name,
//                    modifier = Modifier
//                        .size(100.dp)
//                        .clip(RoundedCornerShape(8.dp)),
//                    contentScale = ContentScale.Crop
//                )
//            }
//
//            IconButton(
//                onClick = onAddToCart,
//                modifier = Modifier
//                    .padding(start = 8.dp)
//                    .size(32.dp)
//                    .background(
//                        color = MaterialTheme.colorScheme.primary,
//                        shape = CircleShape
//                    )
//            ) {
////                Icon(
////                    imageVector = Icons.Default.Add,
////                    contentDescription = "Add to Cart",
////                    tint = Color.White,
////                    modifier = Modifier.size(16.dp)
////                )
//            }
//        }
//    }
//}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MenuScreen(
//    navController: NavController,
//    restaurantId: String // This will be passed from navigation
//) {
//    // In a real app, you would fetch this data based on restaurantId
//    val restaurant = remember {
//        RestaurantDetails(
//            id = "1",
//            name = "Sparta Restaurant",
//            imageUrl = "/api/placeholder/400/200",
//            rating = 4.5,
//            deliveryFee = 200.0,
//            deliveryTime = "30-45 min",
//            openingHours = "09:00",
//            closingHours = "23:00",
//            menuItems = listOf(
//                MenuItem("1", "Mega Pizza", 1000.0, "/api/placeholder/200/200"),
//                MenuItem("2", "Tacos", 500.0, "/api/placeholder/200/200"),
//                MenuItem("3", "Burger", 450.0, "/api/placeholder/200/200"),
//                // Add more menu items as needed
//            )
//        )
//    }
//
//    val context = LocalContext.current
//
//    Scaffold(
//        topBar = {
//            SmallTopAppBar(
//                title = { Text(restaurant.name) },
//                navigationIcon = {
//                    IconButton(onClick = { navController.navigateUp() }) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(padding)
//        ) {
//            // Restaurant Image
//            item {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(200.dp)
//                ) {
//                    AsyncImage(
//                        model = restaurant.imageUrl,
//                        contentDescription = "Restaurant Image",
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Crop
//                    )
//                }
//            }
//
//            // Restaurant Details Section
//            item {
//                RestaurantDetailsSection(restaurant)
//            }
//
//            // Menu Items
//            item {
//                Text(
//                    text = "Menu",
//                    style = MaterialTheme.typography.headlineSmall,
//                    modifier = Modifier.padding(16.dp)
//                )
//            }
//
//            items(restaurant.menuItems) { menuItem ->
//                MenuItemCard(
//                    menuItem = menuItem,
//                    onAddToCart = {
//                        Toast.makeText(
//                            context,
//                            "${menuItem.name} added to cart",
//                            Toast.LENGTH_SHORT
//                        ).show()
//                    }
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun RestaurantDetailsSection(restaurant: RestaurantDetails) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(16.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp)
//        ) {
//            Text(
//                text = restaurant.name,
//                style = MaterialTheme.typography.headlineMedium,
//                fontWeight = FontWeight.Bold
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Icon(
//                    Icons.Default.Star,
//                    contentDescription = null,
//                    tint = MaterialTheme.colorScheme.primary
//                )
//                Text(
//                    text = "${restaurant.rating}",
//                    style = MaterialTheme.typography.bodyLarge,
//                    modifier = Modifier.padding(start = 4.dp)
//                )
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                InfoItem(
//                    icon = Icons.Default.Payments,
//                    text = "Delivery: ${restaurant.deliveryFee} DA"
//                )
//                InfoItem(
//                    icon = Icons.Default.Timer,
//                    text = restaurant.deliveryTime
//                )
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            InfoItem(
//                icon = Icons.Default.Schedule,
//                text = "Hours: ${restaurant.openingHours} - ${restaurant.closingHours}"
//            )
//        }
//    }
//}
//
//@Composable
//fun InfoItem(
//    icon: ImageVector,
//    text: String
//) {
//    Row(
//        verticalAlignment = Alignment.CenterVertically,
//        modifier = Modifier.padding(vertical = 4.dp)
//    ) {
//        Icon(
//            imageVector = icon,
//            contentDescription = null,
//            modifier = Modifier.size(20.dp)
//        )
//        Text(
//            text = text,
//            style = MaterialTheme.typography.bodyMedium,
//            modifier = Modifier.padding(start = 4.dp)
//        )
//    }
//}
//
//@Composable
//fun MenuItemCard(
//    menuItem: MenuItem,
//    onAddToCart: () -> Unit
//) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(8.dp),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Row(
//                modifier = Modifier.weight(1f),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                // Food Image
//                AsyncImage(
//                    model = menuItem.imageUrl,
//                    contentDescription = menuItem.name,
//                    modifier = Modifier
//                        .size(80.dp)
//                        .clip(RoundedCornerShape(8.dp)),
//                    contentScale = ContentScale.Crop
//                )
//
//                Spacer(modifier = Modifier.width(16.dp))
//
//                // Food Details
//                Column {
//                    Text(
//                        text = menuItem.name,
//                        style = MaterialTheme.typography.titleMedium
//                    )
//                    Text(
//                        text = "${menuItem.price} DA",
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = MaterialTheme.colorScheme.primary
//                    )
//                }
//            }
//
//            // Add to Cart Button
//            IconButton(
//                onClick = onAddToCart,
//                modifier = Modifier
//                    .padding(start = 8.dp)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Add,
//                    contentDescription = "Add to Cart",
//                    tint = MaterialTheme.colorScheme.primary
//                )
//            }
//        }
//    }
//}