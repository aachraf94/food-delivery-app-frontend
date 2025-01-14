package com.example.fooddeliveryappfrontend.ui.screens.cart

import android.widget.Toast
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
import androidx.compose.foundation.layout.size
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
import androidx.compose.material.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.ui.navigation.Screen
import com.example.fooddeliveryappfrontend.viewModels.CartItem
import com.example.fooddeliveryappfrontend.viewModels.CartViewModel
import com.example.fooddeliveryappfrontend.viewModels.LoginViewModel
import com.example.fooddeliveryappfrontend.viewModels.OrderViewModel
import kotlinx.coroutines.launch

@Composable
fun CartScreen(
    viewModel: CartViewModel,
    orderViewModel: OrderViewModel,
    navController: NavController,
    loginViewModel: LoginViewModel
) {
    val cartItems = viewModel.cartItems.collectAsState(initial = emptyList()).value
    val subtotal = viewModel.subtotal.collectAsState(initial = 0.0f).value
    val deliveryFee = viewModel.deliveryFee.collectAsState(initial = 0.0f).value
    val total = viewModel.total.collectAsState(initial = 0.0f).value
    var showConfirmDialog by remember { mutableStateOf(false) }
    var deliveryNotes by remember { mutableStateOf("") }
    val isLoading = orderViewModel.isLoading.collectAsState().value
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val orderCreated = orderViewModel.orderCreated.collectAsState().value


    // Initialize LoginViewModel
    LaunchedEffect(Unit) {
        loginViewModel.init(context)
        orderViewModel.init(context)
    }

    LaunchedEffect(orderCreated) {
        if (orderCreated) {
            // Clear cart and navigate back
            viewModel.clearCart()
            Toast.makeText(context, "Order placed successfully!", Toast.LENGTH_LONG).show()
            navController.navigateUp()
        }
    }

    // Order confirmation dialog
    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false },
            title = { Text("Add Delivery Notes") },
            text = {
                OutlinedTextField(
                    value = deliveryNotes,
                    onValueChange = { deliveryNotes = it },
                    label = { Text("Delivery Notes (Optional)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        orderViewModel.createOrder(
                            cartItems = cartItems,
                            deliveryNotes = deliveryNotes,
                            onSuccess = {
                                showConfirmDialog = false
                            },
                            onError = { error ->
                                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading && cartItems.isNotEmpty()
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text(text = "CONFIRM ORDER", fontSize = 16.sp)
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }








//            confirmButton = {
//                Button(
//                    onClick = {
//                        // Handle confirm action, e.g., place order
//                        showConfirmDialog = false // Close the dialog
//                        Toast.makeText(context, "Order confirmed!", Toast.LENGTH_SHORT).show()
//                    },
//                    modifier = Modifier.fillMaxWidth(),
//                    enabled = cartItems.isNotEmpty()
//                ) {
//                    Text(text = "CONFIRM", fontSize = 16.sp)
//                }
//            },
//            dismissButton = {
//                TextButton(onClick = { showConfirmDialog = false }) {
//                    Text("Cancel")
//                }
//            }
//        )
//    }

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
                showConfirmDialog = true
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
            Text(text = cartItem.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(text = cartItem.description, fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
            Text(text = "${cartItem.price} DA", fontSize = 16.sp, fontWeight = FontWeight.Bold)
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

