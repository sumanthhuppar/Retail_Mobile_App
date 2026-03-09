package com.shopease.app.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.shopease.app.R
import com.shopease.app.model.CartItem

class CartAdapter(
    private var cartItems: List<CartItem>,
    private val onQuantityChanged: (Int, Int) -> Unit,
    private val onRemoveItem: (Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    private val productEmojis = mapOf(
        "headphones" to "🎧", "smartwatch" to "⌚", "speaker" to "🔊",
        "laptop_stand" to "💻", "charger" to "🔋", "usb_hub" to "🔌",
        "denim_jacket" to "🧥", "sneakers" to "👟", "tshirt" to "👕",
        "wallet" to "👛", "sunglasses" to "🕶️", "backpack" to "🎒",
        "candles" to "🕯️", "pillows" to "🛋️", "plant_pot" to "🪴",
        "wall_art" to "🖼️", "skincare" to "🧴", "perfume" to "🌸",
        "hair_kit" to "💇", "yoga_mat" to "🧘", "fitness_band" to "💪",
        "resistance_bands" to "🏋️", "books_novel" to "📖", "books_selfhelp" to "📘",
        "blocks" to "🧱", "rc_car" to "🏎️", "tea" to "🍵", "snack_box" to "🥜"
    )

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productEmoji: TextView = itemView.findViewById(R.id.tvCartItemEmoji)
        val name: TextView = itemView.findViewById(R.id.tvCartItemName)
        val price: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        val originalPrice: TextView = itemView.findViewById(R.id.tvCartItemOriginalPrice)
        val quantity: TextView = itemView.findViewById(R.id.tvCartItemQuantity)
        val btnMinus: ImageButton = itemView.findViewById(R.id.btnMinus)
        val btnPlus: ImageButton = itemView.findViewById(R.id.btnPlus)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val product = cartItem.product

        holder.productEmoji.text = productEmojis[product.imageResName] ?: "📦"
        holder.name.text = product.name
        holder.price.text = "₹${String.format("%,.0f", cartItem.totalPrice)}"
        holder.originalPrice.text = "₹${String.format("%,.0f", product.originalPrice * cartItem.quantity)}"
        holder.originalPrice.paintFlags = holder.originalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        holder.quantity.text = cartItem.quantity.toString()

        holder.btnMinus.setOnClickListener {
            if (cartItem.quantity > 1) {
                onQuantityChanged(product.id, cartItem.quantity - 1)
            }
        }

        holder.btnPlus.setOnClickListener {
            onQuantityChanged(product.id, cartItem.quantity + 1)
        }

        holder.btnRemove.setOnClickListener {
            onRemoveItem(product.id)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateItems(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged()
    }
}
