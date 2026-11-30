package com.bgramma.storeorder.model

data class OrderInputDto(
    val menuId: Long,
    val tableNumber: Int,
    val quantity: Int,
    val options: List<Any> = emptyList()
)