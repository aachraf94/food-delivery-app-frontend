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
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import java.time.LocalDateTime




data class LoginData(
    val token: String,
    val user: User
)


data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)



data class RegisterRequest(
    val email: String,
    val userName: String,
    val password: String,
    val phone: String?,
    val address: String?
)

// Update RegisterResponse to match the backend format
data class RegisterResponse(
    val success: Boolean,
    val message: String,
    val data: UserData? = null,
    val error: String? = null
)

data class UserData(
    val id: Int,
    val userName: String,
    val email: String,
    val phone: String?,
    val profilePicture: String?,
    val role: String,
    val createdAt: String,
    val isActive: Boolean
)

//// Data classes for order creation
//data class CreateOrderRequest(
//    val restaurantId: Int,
//    val deliveryNotes: String?,
//    val items: List<CreateOrderItemRequest>
//)



// Update error response format
data class ErrorResponse(
    val error: String
)

data class LoginRequest(val email: String, val password: String)

data class ProfileResponse(
    val success: Boolean,
    val message: String,
    val data: User
)

data class ChangePasswordRequest(
    val oldPassword: String,
    val newPassword: String
)

data class BaseResponse(
    val success: Boolean,
    val message: String
)

data class GoogleAuthRequest(
    val idToken: String
)
data class ForgotPasswordRequest(
    val email: String
)

//data class GoogleAuthResponse(
//    val success: Boolean,
//    val message: String,
//    val data: AuthData?
//)

interface AuthService {
    @POST("users/login")
    @Headers("Content-Type: application/json")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("users/profile")
    suspend fun getProfile(@Header("Authorization") token: String): Response<ProfileResponse>

    @POST("users/register")
    @Headers("Content-Type: application/json")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @PUT("users/profile")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body updateData: Map<String, String>
    ): Response<ProfileResponse>

    @PUT("users/change-password")
    suspend fun changePassword(
        @Header("Authorization") token: String,
        @Body passwordData: ChangePasswordRequest
    ): Response<BaseResponse>

    @POST("users/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<BaseResponse>

}

data class OrderItemRequest(
    val foodId: Int,
    val quantity: Int,
    val addons: String? = null
)

data class CreateOrderRequest(
    val userId: Int? = null, // Backend will get this from token
    val restaurantId: Int,
    val deliveryAddress: String,
    val deliveryNotes: String?,
    val items: List<OrderItemRequest>
)


interface RestaurantsApi {
    @GET("restaurants")
    suspend fun getRestaurants(
        @Header("Authorization") token: String
    ): Response<RestaurantResponse>

    @GET("restaurants/search")
    suspend fun searchRestaurants(
        @Header("Authorization") token: String,
        @Query("q") query: String?,
        @Query("cuisine") cuisine: String?
    ): Response<RestaurantResponse>



}

data class RestaurantResponse(
    val success: Boolean,
    val message: String,
    val data: List<Restaurant>,
    val pagination: Pagination
)



data class Pagination(
    val currentPage: Int,
    val totalPages: Int,
    val totalItems: Int,
    val hasMore: Boolean
)

interface OrderApiService {


//    @POST("orders/create")
//    suspend fun createOrder(
//        @Header("Authorization") token: String,
//        @Body request: CreateOrderRequest
//    ): Response<Order>

    @POST("orders/create")
    suspend fun createOrder(
        @Header("Authorization") token: String,
        @Body orderRequest: CreateOrderRequest
    ): Response<Order>

//    @POST("orders")
//    suspend fun createOrder(
//        @Header("Authorization") token: String,
//        @Body orderRequest: CreateOrderRequest
//    ): Response<ApiResponse<Order>>
}



//    @GET("restaurants/{id}")
//    suspend fun getRestaurantById(
//        @Header("Authorization") token: String,
//        @Path("id") restaurantId: Int
//    ): Response<ApiResponse<Restaurant>>