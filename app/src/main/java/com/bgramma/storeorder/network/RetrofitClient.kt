package com.bgramma.storeorder.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8080"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val menuApi : MenuApi = retrofit.create(MenuApi::class.java)
    val categoryApi : CategoryApi = retrofit.create(CategoryApi::class.java)

    val orderApi : OrderApi = retrofit.create(OrderApi::class.java)
}
