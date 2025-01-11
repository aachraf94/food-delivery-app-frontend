package com.example.fooddeliveryappfrontend.data.api

import com.google.gson.GsonBuilder
import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonWriter
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

// Modify ApiClient.kt to add custom date adapter
object ApiClient {
    private const val BASE_URL = "https://food-delivery-app-backend-1-mz72.onrender.com/"

    private val gson = GsonBuilder()
        .registerTypeAdapter(LocalDateTime::class.java, object : TypeAdapter<LocalDateTime>() {
            override fun write(out: JsonWriter, value: LocalDateTime?) {
                value?.let { out.value(it.toString()) }
            }

            override fun read(input: JsonReader): LocalDateTime? {
                return try {
                    LocalDateTime.parse(input.nextString())
                } catch (e: Exception) {
                    null
                }
            }
        })
        .create()

    private val client by lazy {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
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
