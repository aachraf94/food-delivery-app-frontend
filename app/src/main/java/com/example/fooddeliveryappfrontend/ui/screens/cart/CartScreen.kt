package com.example.fooddeliveryappfrontend.ui.screens.cart

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.viewModels.CartItem
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel

@Composable
fun CartScreen(
    viewModel: CartViewModel,
    navController: NavController
) {
    val cartItems = viewModel.cartItems.collectAsState(initial = emptyList()).value
    val subtotal = viewModel.subtotal.collectAsState(initial = 0.0f).value
    val deliveryFee = viewModel.deliveryFee.collectAsState(initial = 0.0f).value
    val total = viewModel.total.collectAsState(initial = 0.0f).value

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        if (cartItems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Your cart is empty",
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Text(
                text = cartItems.firstOrNull()?.restaurantName ?: "",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { cartItem ->
                    CartItemCard(
                        cartItem = cartItem,
                        onAddQuantity = { viewModel.updateQuantity(cartItem.foodId, true) },
                        onRemoveQuantity = { viewModel.updateQuantity(cartItem.foodId, false) },
                        onRemoveItem = { viewModel.removeFromCart(cartItem.foodId) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            SummarySection(
                subtotal = subtotal.toInt(),
                deliveryFee = deliveryFee.toInt(),
                total = total.toInt()
            )

            Spacer(modifier = Modifier.height(16.dp))
            AddMoreItemsSection(onClick = { navController.navigateUp() })

            Spacer(modifier = Modifier.height(16.dp))
            ConfirmButton(onClick = {
                // Implement order confirmation
            })
        }
    }
}

@Composable
fun CartItemCard(
    cartItem: CartItem,
    onAddQuantity: () -> Unit,
    onRemoveQuantity: () -> Unit,
    onRemoveItem: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
//            Text(text = cartItem.food.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
//            Text(text = cartItem.food.description, fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
//            Text(text = "${cartItem.food.price} DA", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onRemoveQuantity) {
                Icon(Icons.Default.Remove, contentDescription = "Remove")
            }
            Text(text = cartItem.quantity.toString(), fontSize = 16.sp, modifier = Modifier.padding(horizontal = 8.dp))
            IconButton(onClick = onAddQuantity) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
        IconButton(onClick = onRemoveItem) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}

@Composable
fun SummarySection(subtotal: Int, deliveryFee: Int, total: Int) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Subtotal", fontSize = 16.sp)
            Text(text = "$subtotal DA", fontSize = 16.sp)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Delivery", fontSize = 16.sp)
            Text(text = "$deliveryFee DA", fontSize = 16.sp)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Total", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = "$total DA", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun AddMoreItemsSection(onClick: () -> Unit) {
    Text(
        text = "Add more items",
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
fun ConfirmButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "CONFIRM", fontSize = 16.sp)
    }
}

