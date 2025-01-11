package com.example.fooddeliveryappfrontend.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "http://192.168.56.2:3000" // Use this for local testing with Android Emulator

    private val client by lazy {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}























//
//import okhttp3.OkHttpClient
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//
//// RetrofitClient.kt
//object RetrofitClient {
//    private const val BASE_URL = "YOUR_API_BASE_URL"
//
//    private val okHttpClient = OkHttpClient.Builder()
//        .addInterceptor { chain ->
//            val request = chain.request().newBuilder()
//                .addHeader("Content-Type", "application/json")
//                .build()
//            chain.proceed(request)
//        }
//        .build()
//
//    private val retrofit = Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()
//
//    val apiService: ApiService = retrofit.create(ApiService::class.java)
//}



//object RetrofitClient {
//    private const val BASE_URL = "YOUR_API_BASE_URL"
//    private var authToken: String? = null
//
//    fun updateAuthToken(token: String) {
//        authToken = token
//    }
//
//    private val okHttpClient = OkHttpClient.Builder()
//        .addInterceptor { chain ->
//            val originalRequest = chain.request()
//            val requestBuilder = originalRequest.newBuilder()
//                .header("Content-Type", "application/json")
//
//            // Add auth token if available
//            authToken?.let {
//                requestBuilder.header("Authorization", "Bearer $it")
//            }
//
//            chain.proceed(requestBuilder.build())
//        }
//        .authenticator { _, response ->
//            // Handle 401 responses here
//            // Could trigger a token refresh if implemented
//            null
//        }
//        .build()
//
//    private val retrofit = Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()
//
//    val apiService: ApiService = retrofit.create(ApiService::class.java)
//}
