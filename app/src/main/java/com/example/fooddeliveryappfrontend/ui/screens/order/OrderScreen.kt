package com.example.fooddeliveryappfrontend.ui.screens.order

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fooddeliveryappfrontend.model.Order

//@Composable
//fun OrdersScreen(viewModel: OrdersViewModel, navController: NavController) {
//    val orders by viewModel.orders.collectAsState(initial = emptyList())
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//            .background(MaterialTheme.colorScheme.background)
//    ) {
//        Text(
//            text = "Orders",
//            style = MaterialTheme.typography.titleLarge,
//            modifier = Modifier.padding(bottom = 16.dp)
//        )
//
//        LazyColumn(
//            verticalArrangement = Arrangement.spacedBy(16.dp)
//        ) {
//            items(orders) { order ->
//                OrderCard(order = order, onDetailsClick = {
//                    // Navigate to the order details screen
//                    navController.navigate("orderDetails/${order.id}")
//                })
//            }
//        }
//    }
//}
//
//@Composable
//fun OrderCard(order: Order, onDetailsClick: () -> Unit) {
//    Card(
//        shape = RoundedCornerShape(12.dp),
//        elevation = CardDefaults.cardElevation(4.dp),
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 8.dp)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp)
//        ) {
//            Text(text = "Order ID : ${order.id}", style = MaterialTheme.typography.bodyMedium)
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Restaurant : ${order.restaurantName}",
//                style = MaterialTheme.typography.bodyMedium,
//                fontWeight = FontWeight.Bold
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Order Date and Time : ${order.dateTime}",
//                style = MaterialTheme.typography.bodyMedium
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Total Price : ${order.totalPrice} DA",
//                style = MaterialTheme.typography.bodyMedium,
//                fontWeight = FontWeight.Bold
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = "Order Status : ${order.status}",
//                style = MaterialTheme.typography.bodyMedium,
//                color = if (order.status == "Being Prepared") Color(0xFFF57C00) else Color.Gray
//            )
//            Spacer(modifier = Modifier.height(16.dp))
//            Button(
//                onClick = onDetailsClick,
//                shape = RoundedCornerShape(8.dp),
//                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
//                modifier = Modifier.align(Alignment.End)
//            ) {
//                Text(text = "Details", color = Color.Black)
//            }
//        }
//    }
//}
//
