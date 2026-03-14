package com.campusos.app.ui.canteen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.campusos.app.data.model.CartItem
import com.campusos.app.databinding.ItemCartBinding

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cartItem = cartItems[position]

        holder.binding.tvCartItemName.text =
            "${cartItem.menuItem.emoji} ${cartItem.menuItem.name}"
        holder.binding.tvCartItemPrice.text =
            "₹${cartItem.menuItem.price * cartItem.quantity}"
        holder.binding.tvQty.text = "×${cartItem.quantity}"

        holder.binding.btnRemove.setOnClickListener {
            if (cartItem.quantity > 1) {
                cartItem.quantity--
                notifyItemChanged(position)
            } else {
                cartItems.removeAt(position)
                notifyItemRemoved(position)
            }
            onCartChanged()
        }
    }

    override fun getItemCount() = cartItems.size
}