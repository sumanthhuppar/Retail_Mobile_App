package com.shopease.app.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.shopease.app.R
import com.shopease.app.adapter.ProductAdapter
import com.shopease.app.data.CartManager
import com.shopease.app.data.MockData

class ProductListActivity : AppCompatActivity() {

    private var categoryId: Int = 0
    private lateinit var tvCartBadge: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        categoryId = intent.getIntExtra("category_id", 0)
        val categoryName = intent.getStringExtra("category_name") ?: "All Products"

        val tvTitle = findViewById<TextView>(R.id.tvCategoryTitle)
        tvTitle.text = categoryName

        tvCartBadge = findViewById(R.id.tvCartBadgeList)

        // Get products by category
        val products = if (categoryId == 0) MockData.products else MockData.getProductsByCategory(categoryId)

        val tvCount = findViewById<TextView>(R.id.tvProductCount)
        tvCount.text = "${products.size} Products"

        // Setup RecyclerView
        val rvProducts = findViewById<RecyclerView>(R.id.rvProductList)
        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = ProductAdapter(products) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("product_id", product.id)
            startActivity(intent)
        }

        // Back button
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }

        // Cart button
        findViewById<FrameLayout>(R.id.btnCartList).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val count = CartManager.getCartCount()
        if (count > 0) {
            tvCartBadge.visibility = View.VISIBLE
            tvCartBadge.text = count.toString()
        } else {
            tvCartBadge.visibility = View.GONE
        }
    }
}
