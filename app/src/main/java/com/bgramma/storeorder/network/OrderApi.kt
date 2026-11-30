package com.bgramma.storeorder.network

import com.bgramma.storeorder.model.OrderInputDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface OrderApi {

    @POST("/api/orders")
    suspend fun postOrder(
        @Body orderInputDto: List<OrderInputDto>
    ): Response<Unit>
}