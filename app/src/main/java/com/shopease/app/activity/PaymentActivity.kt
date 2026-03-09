package com.shopease.app.activity

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.shopease.app.R
import com.shopease.app.data.CartManager

class PaymentActivity : AppCompatActivity() {

    private var selectedPayment = "credit_card"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        setupOrderSummary()
        setupPaymentOptions()
        setupClickListeners()
    }

    private fun setupOrderSummary() {
        val subtotal = CartManager.getSubtotal()
        val shipping = CartManager.getShippingCost()
        val discount = CartManager.getDiscount()
        val total = CartManager.getTotal()

        findViewById<TextView>(R.id.tvPaySubtotal).text = "₹${String.format("%,.0f", subtotal)}"
        findViewById<TextView>(R.id.tvPayShipping).text = if (shipping == 0.0) "FREE" else "₹${String.format("%,.0f", shipping)}"
        findViewById<TextView>(R.id.tvPayDiscount).text = "-₹${String.format("%,.0f", discount)}"
        findViewById<TextView>(R.id.tvPayTotal).text = "₹${String.format("%,.0f", total)}"
        findViewById<TextView>(R.id.tvPayBottomTotal).text = "₹${String.format("%,.0f", total)}"
    }

    private fun setupPaymentOptions() {
        val optCreditCard = findViewById<LinearLayout>(R.id.optCreditCard)
        val optUPI = findViewById<LinearLayout>(R.id.optUPI)
        val optCOD = findViewById<LinearLayout>(R.id.optCOD)

        val allOptions = listOf(optCreditCard, optUPI, optCOD)

        optCreditCard.setOnClickListener { selectPaymentOption(allOptions, optCreditCard, "credit_card") }
        optUPI.setOnClickListener { selectPaymentOption(allOptions, optUPI, "upi") }
        optCOD.setOnClickListener { selectPaymentOption(allOptions, optCOD, "cod") }
    }

    private fun selectPaymentOption(allOptions: List<LinearLayout>, selected: LinearLayout, method: String) {
        selectedPayment = method
        allOptions.forEach { option ->
            option.setBackgroundResource(R.drawable.bg_payment_option)
            val indicator = option.getChildAt(option.childCount - 1) as TextView
            indicator.text = "○"
            indicator.setTextColor(resources.getColor(R.color.text_hint, null))
        }
        selected.setBackgroundResource(R.drawable.bg_payment_selected)
        val indicator = selected.getChildAt(selected.childCount - 1) as TextView
        indicator.text = "●"
        indicator.setTextColor(resources.getColor(R.color.primary, null))
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btnBackPayment).setOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btnPayNow).setOnClickListener {
            val total = CartManager.getTotal()
            CartManager.clearCart()
            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("total", total)
            startActivity(intent)
            finish()
        }
    }
}
