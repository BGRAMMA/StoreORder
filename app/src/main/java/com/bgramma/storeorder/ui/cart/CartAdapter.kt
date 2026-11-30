package com.bgramma.storeorder.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bgramma.storeorder.databinding.ItemCartBinding
import com.bgramma.storeorder.room.CartModel
import com.bgramma.storeorder.util.toWonFormat

class CartAdapter(
    private val onDeleteClick : (CartModel) -> Unit,
    private val onUpdateItem : (CartModel, Int) -> Unit
): ListAdapter<CartModel, CartAdapter.CartViewHolder>(diffCallback) {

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
        val item = getItem(position)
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

        holder.binding.tvPrice.text = item.price.toWonFormat()
    }

    class CartViewHolder(val binding: ItemCartBinding)
        : RecyclerView.ViewHolder(binding.root) {
    }

    companion object {
        private val diffCallback = object: DiffUtil.ItemCallback<CartModel>() {
            override fun areItemsTheSame(
                oldItem: CartModel,
                newItem: CartModel
            ): Boolean {
                return oldItem.cartId == newItem.cartId
            }

            override fun areContentsTheSame(
                oldItem: CartModel,
                newItem: CartModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}