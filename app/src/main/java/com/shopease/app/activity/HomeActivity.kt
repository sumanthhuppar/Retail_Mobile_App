package com.shopease.app.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.shopease.app.R
import com.shopease.app.adapter.BannerAdapter
import com.shopease.app.adapter.CategoryAdapter
import com.shopease.app.adapter.ProductAdapter
import com.shopease.app.data.CartManager
import com.shopease.app.data.MockData

class HomeActivity : AppCompatActivity() {

    private lateinit var vpBanner: ViewPager2
    private lateinit var rvCategories: RecyclerView
    private lateinit var rvFlashDeals: RecyclerView
    private lateinit var rvRecommended: RecyclerView
    private lateinit var tvCartBadge: TextView
    private val bannerHandler = Handler(Looper.getMainLooper())
    private var currentBannerPage = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initViews()
        setupBanner()
        setupCategories()
        setupFlashDeals()
        setupRecommended()
        setupClickListeners()
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    private fun initViews() {
        vpBanner = findViewById(R.id.vpBanner)
        rvCategories = findViewById(R.id.rvCategories)
        rvFlashDeals = findViewById(R.id.rvFlashDeals)
        rvRecommended = findViewById(R.id.rvRecommended)
        tvCartBadge = findViewById(R.id.tvCartBadge)
    }

    private fun setupBanner() {
        val bannerAdapter = BannerAdapter(MockData.banners)
        vpBanner.adapter = bannerAdapter
        vpBanner.offscreenPageLimit = 3

        // Auto-scroll
        val runnable = object : Runnable {
            override fun run() {
                currentBannerPage = (currentBannerPage + 1) % MockData.banners.size
                vpBanner.setCurrentItem(currentBannerPage, true)
                bannerHandler.postDelayed(this, 4000)
            }
        }
        bannerHandler.postDelayed(runnable, 4000)
    }

    private fun setupCategories() {
        rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = CategoryAdapter(MockData.categories) { category ->
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("category_id", category.id)
            intent.putExtra("category_name", category.name)
            startActivity(intent)
        }
    }

    private fun setupFlashDeals() {
        rvFlashDeals.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val flashProducts = MockData.getFlashDeals()
        rvFlashDeals.adapter = ProductAdapter(flashProducts) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("product_id", product.id)
            startActivity(intent)
        }
    }

    private fun setupRecommended() {
        rvRecommended.layoutManager = GridLayoutManager(this, 2)
        rvRecommended.isNestedScrollingEnabled = false
        val recommendedProducts = MockData.getRecommendedProducts()
        rvRecommended.adapter = ProductAdapter(recommendedProducts) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("product_id", product.id)
            startActivity(intent)
        }
    }

    private fun setupClickListeners() {
        findViewById<FrameLayout>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<View>(R.id.tvSeeAllCategories).setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("category_id", 0)
            intent.putExtra("category_name", "All Products")
            startActivity(intent)
        }

        findViewById<View>(R.id.tvSeeAllDeals).setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("category_id", 0)
            intent.putExtra("category_name", "Flash Deals")
            startActivity(intent)
        }
    }

    private fun updateCartBadge() {
        val count = CartManager.getCartCount()
        if (count > 0) {
            tvCartBadge.visibility = View.VISIBLE
            tvCartBadge.text = count.toString()
        } else {
            tvCartBadge.visibility = View.GONE
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        bannerHandler.removeCallbacksAndMessages(null)
    }
}
