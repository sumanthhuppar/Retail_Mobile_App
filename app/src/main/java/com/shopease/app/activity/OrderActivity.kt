package com.shopease.app.activity

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.shopease.app.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val total = intent.getDoubleExtra("total", 0.0)

        // Generate order details
        val orderId = "#SE${SimpleDateFormat("yyyyMMddHHmm", Locale.getDefault()).format(Date())}"
        val orderDate = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(Date())

        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, 5)
        val deliveryDate = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(calendar.time)

        findViewById<TextView>(R.id.tvOrderId).text = orderId
        findViewById<TextView>(R.id.tvOrderDate).text = orderDate
        findViewById<TextView>(R.id.tvOrderTotal).text = "₹${String.format("%,.0f", total)}"
        findViewById<TextView>(R.id.tvEstDelivery).text = deliveryDate

        // Button actions
        findViewById<MaterialButton>(R.id.btnTrackOrder).setOnClickListener {
            android.widget.Toast.makeText(this, "Order tracking - Coming soon!", android.widget.Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialButton>(R.id.btnContinueShopping).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
