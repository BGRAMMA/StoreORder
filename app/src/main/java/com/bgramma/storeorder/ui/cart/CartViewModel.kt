package com.bgramma.storeorder.ui.cart

import android.util.Log
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bgramma.storeorder.model.MenuModel
import com.bgramma.storeorder.model.OrderInputDto
import com.bgramma.storeorder.network.RetrofitClient
import com.bgramma.storeorder.room.CartDao
import com.bgramma.storeorder.room.CartModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartDao : CartDao
) : ViewModel() {

    /**
     * 장바구니 조회
     */
    val cartItems: LiveData<List<CartModel>> = cartDao.getAllCartItem()

    /**
     * 장바구니 담기
     */
    fun addCartItem(menuModel: MenuModel, quantity: Int, totalPrice: Int) {
        viewModelScope.launch {
            try {
                // 기존에 추가된 메뉴와 같은 메뉴일 경우
                val existItem = cartDao.getCartItemByMenuId(menuModel.id)
                if ( existItem != null ) {
                    val updatedItem = existItem.copy(
                        quantity = existItem.quantity + quantity,
                        price    = existItem.price + totalPrice
                    )

                    cartDao.updateCartItem(updatedItem)
                } else {
                    // 추가된 적 없던 메뉴일 경우
                    val cartItem = CartModel(
                        cartId = 0,
                        menuName = menuModel.name,
                        menuId = menuModel.id,
                        quantity = quantity,
                        price = totalPrice,
                        unitPrice = menuModel.price
                    )

                    cartDao.insertCartItem(cartItem)
                }

            } catch (e: Exception) {
                Log.e("CartViewModel", "장바구니 추가 실패", e)
            }
        }
    }

    /**
     * 장바구니 비우기
     */
    fun clearCartItems() {
        viewModelScope.launch {
            try {
                cartDao.clearCart()
            } catch (e: Exception) {
                Log.e("CartViewModel", "장바구니 비우기 실패", e)
            }
        }
    }

    /**
     * 장바구니 메뉴 삭제
     */
    fun deleteCartItem(cartModel: CartModel) {
        viewModelScope.launch {
            try {
                cartDao.deleteCartItem(cartModel)
            } catch (e: Exception) {
                Log.e("CartViewModel", "장바구니 삭제 실패", e)
            }
        }
    }

    /**
     * 장바구니 메뉴 정보 변경
     */
    fun updateCartItem(cartModel: CartModel, newQuantity: Int) {
        if ( newQuantity < 1 ) {
            return
        }

        val updatedPrice = cartModel.unitPrice * newQuantity
        val updatedItem = cartModel.copy(quantity = newQuantity, price = updatedPrice)

        viewModelScope.launch {
            try {
                cartDao.updateCartItem(updatedItem)
            } catch (e: Exception) {
                Log.e("CartViewModel", "장바구니 정보 변경 실패", e)
            }
        }
    }

    fun orderCartItem(
        cartList: List<CartModel>,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.orderApi.postOrder(
                    cartList.map { cartModel ->
                        OrderInputDto(
                            cartModel.menuId,
                            3,
                            cartModel.quantity
                        )
                    }
                )

                if ( response.isSuccessful ) {
                    cartDao.clearCart()
                    onResult(true)
                } else {
                    Log.e("CartViewModel", "네트워크 통신 실패 : " + response.code())
                    onResult(false)
                }
            } catch (e: Exception) {
                Log.e("CartViewModel", "주문 실패", e)
                onResult(false)
            }
        }
    }
}