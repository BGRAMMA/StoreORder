package com.bgramma.storeorder.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface CartDao {
    @Insert
    suspend fun insertCartItem(item: CartModel)

    @Query("SELECT * FROM cart_table")
    fun getAllCartItem(): LiveData<List<CartModel>>

    @Query("SELECT * FROM cart_table WHERE menuId = :menuId LIMIT 1")
    suspend fun getCartItemByMenuId(menuId: Long): CartModel?

    @Query("DELETE FROM cart_table")
    suspend fun clearCart()

//    @Query("DELETE FROM cart_table WHERE cartId = :cartId")
    @Delete
    suspend fun deleteCartItem(item: CartModel)

    @Update
    suspend fun updateCartItem(item: CartModel)
}