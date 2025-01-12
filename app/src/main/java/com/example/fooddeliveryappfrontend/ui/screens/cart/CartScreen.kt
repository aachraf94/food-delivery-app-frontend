package com.example.fooddeliveryappfrontend.ui.screens.cart

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CartScreen() {
    val cartItems = remember {
        mutableStateListOf(
            CartItem("Cookie Sandwich", "Shortbread, chocolate turtle cookies, and red velvet.", 8000, 1),
            CartItem("Cookie Sandwich", "Shortbread, chocolate turtle cookies, and red velvet.", 8000, 1),
            CartItem("Cookie Sandwich", "Shortbread, chocolate turtle cookies, and red velvet.", 8000, 1)
        )
    }
    val deliveryFee = 500
    val subtotal = cartItems.sumOf { it.price * it.quantity }
    val total = subtotal + deliveryFee

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "House Of Burgers",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(cartItems.size) { index ->
                CartItemCard(
                    cartItem = cartItems[index],
                    onAddQuantity = { cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity + 1) },
                    onRemoveQuantity = {
                        if (cartItems[index].quantity > 1) {
                            cartItems[index] = cartItems[index].copy(quantity = cartItems[index].quantity - 1)
                        }
                    },
                    onRemoveItem = { cartItems.removeAt(index) }
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        SummarySection(subtotal = subtotal, deliveryFee = deliveryFee, total = total)
        Spacer(modifier = Modifier.height(16.dp))
        AddMoreItemsSection(onClick = { /* Navigate to restaurant view */ })
        Spacer(modifier = Modifier.height(16.dp))
        ConfirmButton(onClick = { /* Confirm order */ })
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
            Text(
                text = "-",
                modifier = Modifier.clickable { onRemoveQuantity() }.padding(8.dp),
                fontSize = 18.sp
            )
            Text(text = cartItem.quantity.toString(), fontSize = 16.sp, modifier = Modifier.padding(8.dp))
            Text(
                text = "+",
                modifier = Modifier.clickable { onAddQuantity() }.padding(8.dp),
                fontSize = 18.sp
            )
        }
        Text(
            text = "🗑️",
            modifier = Modifier.clickable { onRemoveItem() }.padding(8.dp),
            fontSize = 16.sp
        )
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

data class CartItem(
    val name: String,
    val description: String,
    val price: Int,
    var quantity: Int
)