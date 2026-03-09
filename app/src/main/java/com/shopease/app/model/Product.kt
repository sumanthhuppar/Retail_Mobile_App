package com.shopease.app.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double,
    val rating: Float,
    val reviewCount: Int,
    val categoryId: Int,
    val imageResName: String,
    val discount: Int,
    val isInStock: Boolean = true,
    val colors: List<String> = listOf("#000000", "#FF6B35", "#1A1A2E", "#28A745"),
    val sizes: List<String> = listOf("S", "M", "L", "XL")
)
