package com.shopease.app.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.shopease.app.R
import com.shopease.app.model.Product

class ProductAdapter(
    private var products: List<Product>,
    private val onProductClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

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

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productEmoji: TextView = itemView.findViewById(R.id.tvProductEmoji)
        val name: TextView = itemView.findViewById(R.id.tvProductName)
        val price: TextView = itemView.findViewById(R.id.tvProductPrice)
        val originalPrice: TextView = itemView.findViewById(R.id.tvOriginalPrice)
        val rating: RatingBar = itemView.findViewById(R.id.ratingBar)
        val reviewCount: TextView = itemView.findViewById(R.id.tvReviewCount)
        val discount: TextView = itemView.findViewById(R.id.tvDiscount)

        init {
            itemView.setOnClickListener {
                onProductClick(products[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product_grid, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.productEmoji.text = productEmojis[product.imageResName] ?: "📦"
        holder.name.text = product.name
        holder.price.text = "₹${String.format("%,.0f", product.price)}"
        holder.originalPrice.text = "₹${String.format("%,.0f", product.originalPrice)}"
        holder.originalPrice.paintFlags = holder.originalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        holder.rating.rating = product.rating
        holder.reviewCount.text = "(${product.reviewCount})"
        holder.discount.text = "${product.discount}% OFF"
    }

    override fun getItemCount(): Int = products.size

    fun updateProducts(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }
}
