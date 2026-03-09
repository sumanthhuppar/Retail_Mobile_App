package com.shopease.app.activity

import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.shopease.app.R
import com.shopease.app.data.CartManager
import com.shopease.app.data.MockData
import com.shopease.app.model.Product

class ProductDetailActivity : AppCompatActivity() {

    private var product: Product? = null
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val productId = intent.getIntExtra("product_id", 1)
        product = MockData.getProductById(productId)

        product?.let { setupProductDetails(it) }
        setupClickListeners()
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    private fun setupProductDetails(p: Product) {
        findViewById<TextView>(R.id.tvDetailEmoji).text = productEmojis[p.imageResName] ?: "📦"
        findViewById<TextView>(R.id.tvDetailName).text = p.name
        findViewById<TextView>(R.id.tvDetailPrice).text = "₹${String.format("%,.0f", p.price)}"

        val originalPrice = findViewById<TextView>(R.id.tvDetailOriginalPrice)
        originalPrice.text = "₹${String.format("%,.0f", p.originalPrice)}"
        originalPrice.paintFlags = originalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

        findViewById<TextView>(R.id.tvDetailDiscountPercent).text = "${p.discount}% off"
        findViewById<TextView>(R.id.tvDetailDiscount).text = "${p.discount}% OFF"
        findViewById<RatingBar>(R.id.rbDetailRating).rating = p.rating
        findViewById<TextView>(R.id.tvDetailRatingText).text = "${p.rating} (${p.reviewCount} reviews)"
        findViewById<TextView>(R.id.tvDetailDescription).text = p.description
        findViewById<TextView>(R.id.tvStockStatus).text = if (p.isInStock) "✅ In Stock" else "❌ Out of Stock"

        // Setup sizes
        val llSizes = findViewById<LinearLayout>(R.id.llSizes)
        p.sizes.forEach { size ->
            val tv = TextView(this).apply {
                text = size
                textSize = 14f
                setTextColor(Color.parseColor("#1A1A2E"))
                setPadding(32, 16, 32, 16)
                val bg = GradientDrawable().apply {
                    setStroke(2, Color.parseColor("#E9ECEF"))
                    cornerRadius = 24f
                    setColor(Color.WHITE)
                }
                background = bg
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.marginEnd = 12
                layoutParams = params

                setOnClickListener {
                    // Highlight selected size
                    for (i in 0 until llSizes.childCount) {
                        val child = llSizes.getChildAt(i) as TextView
                        val childBg = GradientDrawable().apply {
                            setStroke(2, Color.parseColor("#E9ECEF"))
                            cornerRadius = 24f
                            setColor(Color.WHITE)
                        }
                        child.background = childBg
                        child.setTextColor(Color.parseColor("#1A1A2E"))
                    }
                    val selectedBg = GradientDrawable().apply {
                        setStroke(2, Color.parseColor("#FF6B35"))
                        cornerRadius = 24f
                        setColor(Color.parseColor("#FFF5F0"))
                    }
                    this.background = selectedBg
                    this.setTextColor(Color.parseColor("#FF6B35"))
                }
            }
            llSizes.addView(tv)
        }
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btnBackDetail).setOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btnAddToCart).setOnClickListener {
            product?.let {
                CartManager.addToCart(it)
                updateCartBadge()
                Toast.makeText(this, "${it.name} added to cart!", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<MaterialButton>(R.id.btnBuyNow).setOnClickListener {
            product?.let {
                CartManager.addToCart(it)
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

        findViewById<FrameLayout>(R.id.btnCartDetail).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        var isWishlisted = false
        findViewById<TextView>(R.id.btnWishlist).setOnClickListener {
            isWishlisted = !isWishlisted
            (it as TextView).text = if (isWishlisted) "❤️" else "🤍"
            val msg = if (isWishlisted) "Added to wishlist" else "Removed from wishlist"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateCartBadge() {
        val badge = findViewById<TextView>(R.id.tvCartBadgeDetail)
        val count = CartManager.getCartCount()
        if (count > 0) {
            badge.visibility = View.VISIBLE
            badge.text = count.toString()
        } else {
            badge.visibility = View.GONE
        }
    }
}
