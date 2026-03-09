package com.shopease.app.data

import com.shopease.app.model.CartItem
import com.shopease.app.model.Product

object CartManager {
    private val cartItems = mutableListOf<CartItem>()

    fun addToCart(product: Product, quantity: Int = 1) {
        val existingItem = cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            existingItem.quantity += quantity
        } else {
            cartItems.add(CartItem(product, quantity))
        }
    }

    fun removeFromCart(productId: Int) {
        cartItems.removeAll { it.product.id == productId }
    }

    fun updateQuantity(productId: Int, quantity: Int) {
        val item = cartItems.find { it.product.id == productId }
        if (quantity <= 0) {
            removeFromCart(productId)
        } else {
            item?.quantity = quantity
        }
    }

    fun getCartItems(): List<CartItem> = cartItems.toList()

    fun getCartCount(): Int = cartItems.sumOf { it.quantity }

    fun getSubtotal(): Double = cartItems.sumOf { it.totalPrice }

    fun getShippingCost(): Double = if (getSubtotal() > 500) 0.0 else 49.0

    fun getDiscount(): Double = getSubtotal() * 0.1

    fun getTotal(): Double = getSubtotal() + getShippingCost() - getDiscount()

    fun clearCart() {
        cartItems.clear()
    }

    fun isInCart(productId: Int): Boolean = cartItems.any { it.product.id == productId }
}
