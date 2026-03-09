package com.shopease.app.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.shopease.app.R
import com.shopease.app.adapter.CartAdapter
import com.shopease.app.data.CartManager

class CartActivity : AppCompatActivity() {

    private lateinit var rvCartItems: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var emptyCartView: LinearLayout
    private lateinit var tvCartItemCount: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvShipping: TextView
    private lateinit var tvDiscount: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvBottomTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        initViews()
        setupCartList()
        setupClickListeners()
        updateUI()
    }

    private fun initViews() {
        rvCartItems = findViewById(R.id.rvCartItems)
        emptyCartView = findViewById(R.id.emptyCartView)
        tvCartItemCount = findViewById(R.id.tvCartItemCount)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvShipping = findViewById(R.id.tvShipping)
        tvDiscount = findViewById(R.id.tvDiscount)
        tvTotal = findViewById(R.id.tvTotal)
        tvBottomTotal = findViewById(R.id.tvBottomTotal)
    }

    private fun setupCartList() {
        rvCartItems.layoutManager = LinearLayoutManager(this)
        cartAdapter = CartAdapter(
            CartManager.getCartItems(),
            onQuantityChanged = { productId, newQuantity ->
                CartManager.updateQuantity(productId, newQuantity)
                refreshCart()
            },
            onRemoveItem = { productId ->
                CartManager.removeFromCart(productId)
                refreshCart()
                Toast.makeText(this, "Item removed from cart", Toast.LENGTH_SHORT).show()
            }
        )
        rvCartItems.adapter = cartAdapter
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btnBackCart).setOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btnCheckout).setOnClickListener {
            if (CartManager.getCartItems().isNotEmpty()) {
                startActivity(Intent(this, PaymentActivity::class.java))
            } else {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<MaterialButton>(R.id.btnApplyCoupon).setOnClickListener {
            Toast.makeText(this, "Coupon applied successfully! 🎉", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialButton>(R.id.btnStartShopping).setOnClickListener {
            finish()
        }
    }

    private fun refreshCart() {
        cartAdapter.updateItems(CartManager.getCartItems())
        updateUI()
    }

    private fun updateUI() {
        val items = CartManager.getCartItems()
        if (items.isEmpty()) {
            emptyCartView.visibility = View.VISIBLE
            rvCartItems.visibility = View.GONE
            findViewById<View>(R.id.couponSection).visibility = View.GONE
            findViewById<View>(R.id.orderSummaryCard).visibility = View.GONE
            findViewById<View>(R.id.bottomCheckout).visibility = View.GONE
        } else {
            emptyCartView.visibility = View.GONE
            rvCartItems.visibility = View.VISIBLE
            findViewById<View>(R.id.couponSection).visibility = View.VISIBLE
            findViewById<View>(R.id.orderSummaryCard).visibility = View.VISIBLE
            findViewById<View>(R.id.bottomCheckout).visibility = View.VISIBLE
        }

        val count = CartManager.getCartCount()
        tvCartItemCount.text = "$count items"

        val subtotal = CartManager.getSubtotal()
        val shipping = CartManager.getShippingCost()
        val discount = CartManager.getDiscount()
        val total = CartManager.getTotal()

        tvSubtotal.text = "₹${String.format("%,.0f", subtotal)}"
        tvShipping.text = if (shipping == 0.0) "FREE" else "₹${String.format("%,.0f", shipping)}"
        tvDiscount.text = "-₹${String.format("%,.0f", discount)}"
        tvTotal.text = "₹${String.format("%,.0f", total)}"
        tvBottomTotal.text = "₹${String.format("%,.0f", total)}"
    }
}
