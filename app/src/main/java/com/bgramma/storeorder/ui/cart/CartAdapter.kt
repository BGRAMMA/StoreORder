package com.bgramma.storeorder.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bgramma.storeorder.databinding.ItemCartBinding
import com.bgramma.storeorder.room.CartModel

class CartAdapter(
    private var cartList: List<CartModel>,
    private val onDeleteClick : (CartModel) -> Unit,
    private val onUpdateItem : (CartModel, Int) -> Unit
): RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {
        val binding
        = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {
        val item = cartList[position]
        holder.binding.tvMenuName.text = item.menuName
        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(item)
        }

        holder.binding.tvCartCount.text = item.quantity.toString()

        holder.binding.btnPlus.setOnClickListener {
            onUpdateItem(item, item.quantity + 1)
        }

        holder.binding.btnMinus.setOnClickListener {
            onUpdateItem(item, item.quantity - 1)
        }

        holder.binding.tvPrice.text = item.price.toString() + "원"
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    class CartViewHolder(val binding: ItemCartBinding)
        : RecyclerView.ViewHolder(binding.root) {

    }

    fun updateCartList(newList: List<CartModel>) {
        cartList = newList
        notifyDataSetChanged()
    }
}