package com.example.fooddeliveryappfrontend.ui.screens.home.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.fooddeliveryappfrontend.R
import com.example.fooddeliveryappfrontend.model.MenuItem
import com.example.fooddeliveryappfrontend.viewModels.FavoritesViewModel

//@Composable
//fun MenuItemCard(
//    menuItem: MenuItem,
//    restaurantName: String,
//    favoritesViewModel: FavoritesViewModel
//) {
//
//    val isFavorite = remember(menuItem.id) {
//        favoritesViewModel.isFavorite(menuItem.id)
//    }
//    Card(
//        modifier = Modifier
//            .size(160.dp)
//            .clip(RoundedCornerShape(12.dp)),
//        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEB3B))
//    ) {
//        Box(modifier = Modifier.fillMaxSize()) {
//            // Favorite Icon
//            IconButton(
//                onClick = { favoritesViewModel.toggleFavorite(restaurantName, menuItem) },
//                modifier = Modifier
//                    .align(Alignment.TopEnd)
//                    .padding(4.dp)
//            ) {
//                Icon(
//                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
//                    contentDescription = "Favorite",
//                    tint = if (isFavorite) Color.Red else Color.Black
//                )
//            }
//
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(12.dp),
//                verticalArrangement = Arrangement.SpaceBetween
//            ) {
//                // Food Image Placeholder
//                Box(
//                    modifier = Modifier
//                        .size(80.dp)
//                        .background(Color.White, CircleShape)
//                        .align(Alignment.CenterHorizontally)
//                )
//
//                Column {
//                    Text(
//                        text = menuItem.name,
//                        style = MaterialTheme.typography.titleMedium,
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis
//                    )
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                        horizontalArrangement = Arrangement.SpaceBetween,
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        Row(verticalAlignment = Alignment.CenterVertically) {
//                            Text(
//                                text = menuItem.rating.toString(),
//                                style = MaterialTheme.typography.bodyMedium
//                            )
//                            Icon(
//                                imageVector = Icons.Filled.Star,
//                                contentDescription = null,
//                                tint = Color(0xFFFFD700),
//                                modifier = Modifier.size(16.dp)
//                            )
//                        }
//                        Text(
//                            text = "${menuItem.price.toInt()} DA",
//                            style = MaterialTheme.typography.bodyMedium
//                        )
//                    }
//                }
//            }
//        }
//    }
//}


@Composable
fun MenuItemCard(
    menuItem: MenuItem,
    restaurantName: String,
    favoritesViewModel: FavoritesViewModel
) {
    val isFavorite = remember(menuItem.id) {
        favoritesViewModel.isFavorite(menuItem.id)
    }

    Card(
        modifier = Modifier
            .size(160.dp)
            .clip(RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEB3B))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Favorite Icon
            IconButton(
                onClick = { favoritesViewModel.toggleFavorite(restaurantName, menuItem) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.Black
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Food Image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(menuItem.imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = menuItem.name,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .align(Alignment.CenterHorizontally),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                    error = painterResource(id = R.drawable.ic_launcher_foreground)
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