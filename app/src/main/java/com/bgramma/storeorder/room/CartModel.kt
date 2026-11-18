package com.bgramma.storeorder.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("cart_table")
data class CartModel(
    @PrimaryKey(autoGenerate = true)
    val cartId      : Long,
    val menuId      : Long,
    val menuName    : String,
    val quantity    : Int,
    val price       : Int,
    val unitPrice   : Int
)