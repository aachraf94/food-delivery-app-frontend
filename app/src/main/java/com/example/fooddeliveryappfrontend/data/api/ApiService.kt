package com.example.fooddeliveryappfrontend.data.api

import android.location.Address
import com.example.fooddeliveryappfrontend.model.DeliveryPerson
import com.example.fooddeliveryappfrontend.model.Food
import com.example.fooddeliveryappfrontend.model.Notification
import com.example.fooddeliveryappfrontend.model.Order
import com.example.fooddeliveryappfrontend.model.Restaurant
import com.example.fooddeliveryappfrontend.model.Review
import com.example.fooddeliveryappfrontend.model.User
import com.example.fooddeliveryappfrontend.viewModels.CartItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path
import java.time.LocalDateTime

data class LoginRequest(val email: String, val password: String)

// Add LoginData class if not already defined
data class LoginData(
    val token: String,
    val user: User
)
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)

data class RestaurantResponse(
    val success: Boolean,
    val message: String,
    val data: List<Restaurant>,
    val pagination: Pagination
)

data class ProfileResponse(
    val success: Boolean,
    val message: String,
    val data: User
)

data class Pagination(
    val currentPage: Int,
    val totalPages: Int,
    val totalItems: Int,
    val hasMore: Boolean
)


interface AuthService {
    @POST("users/login")
    @Headers("Content-Type: application/json")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("users/profile")
    suspend fun getProfile(@Header("Authorization") token: String): Response<ProfileResponse>
}




interface RestaurantsApi {
    @GET("restaurants")
    suspend fun getRestaurants(
        @Header("Authorization") token: String
    ): Response<RestaurantResponse>

//    @GET("restaurants/{id}")
//    suspend fun getRestaurantById(
//        @Header("Authorization") token: String,
//        @Path("id") restaurantId: Int
//    ): Response<ApiResponse<Restaurant>>


}


interface OrderApiService {
    @POST("orders/create")
    suspend fun createOrder(@Body order: CreateOrderRequest): Response<Order>
}

data class CreateOrderRequest(
    val restaurantId: Int,
    val items: List<OrderItemRequest>,
    val deliveryAddress: String,
    val deliveryNotes: String?
)

data class OrderItemRequest(
    val foodId: Int,
    val quantity: Int
)

class OrderRepository(private val orderApiService: OrderApiService) {
    suspend fun createOrder(
        restaurantId: Int,
        items: List<CartItem>,
        deliveryAddress: String,
        deliveryNotes: String?
    ): Result<Order> {
        return try {
            val request = CreateOrderRequest(
                restaurantId = restaurantId,
                items = items.map { OrderItemRequest(it.foodId, it.quantity) },
                deliveryAddress = deliveryAddress,
                deliveryNotes = deliveryNotes
            )

            val response = orderApiService.createOrder(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to create order"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


