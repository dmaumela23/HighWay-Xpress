package com.example.highwayxpress.data.remote

import com.example.highwayxpress.model.Product
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * ----------------------------------------------------------------------
 *  Retrofit service – defines the HTTP API used by the app
 * ----------------------------------------------------------------------
 */
interface ApiService {

    /** GET a list of products (public endpoint) */
    @GET("products")
    suspend fun getProducts(): List<Product>

    /** POST a new order */
    @POST("orders")
    suspend fun postOrder(@Body body: RequestBody): ResponseBody

    /** POST a cart update (add/remove items) */
    @POST("cart")
    suspend fun postCart(@Body body: RequestBody): ResponseBody

    /** Update the FCM token for a given user */
    @PUT("users/{uid}/fcm")
    suspend fun updateFcmToken(
        @Path("uid") uid: String,
        @Body token: Map<String, String>
    ): ResponseBody
}