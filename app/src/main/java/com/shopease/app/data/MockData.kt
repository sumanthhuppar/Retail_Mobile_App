package com.shopease.app.data

import com.shopease.app.model.Banner
import com.shopease.app.model.Category
import com.shopease.app.model.Product

object MockData {

    val categories = listOf(
        Category(1, "Electronics", "ic_electronics", 45),
        Category(2, "Fashion", "ic_fashion", 120),
        Category(3, "Home & Living", "ic_home", 78),
        Category(4, "Beauty", "ic_beauty", 56),
        Category(5, "Sports", "ic_sports", 34),
        Category(6, "Books", "ic_books", 89),
        Category(7, "Toys", "ic_toys", 42),
        Category(8, "Grocery", "ic_grocery", 150)
    )

    val banners = listOf(
        Banner(1, "Summer Sale", "Up to 50% off on Electronics", "50% OFF", "#FF6B35", "#E94560"),
        Banner(2, "New Arrivals", "Latest Fashion Collection 2025", "NEW", "#1A1A2E", "#0F3460"),
        Banner(3, "Flash Deals", "Limited time offers on Home Decor", "70% OFF", "#28A745", "#17A2B8")
    )

    val products = listOf(
        // Electronics
        Product(1, "Wireless Headphones Pro", "Premium noise-cancelling wireless headphones with 40-hour battery life. Features active noise cancellation, transparency mode, and premium drivers for exceptional audio quality.", 2499.0, 4999.0, 4.5f, 234, 1, "headphones", 50),
        Product(2, "Smart Watch Ultra", "Advanced smartwatch with health monitoring, GPS tracking, and 7-day battery life. Water resistant to 50m with AMOLED display.", 3999.0, 7999.0, 4.3f, 189, 1, "smartwatch", 50),
        Product(3, "Bluetooth Speaker", "Portable waterproof speaker with 360° surround sound and 20-hour battery life. Perfect for outdoor adventures.", 1299.0, 2599.0, 4.4f, 312, 1, "speaker", 50),
        Product(4, "Laptop Stand Ergonomic", "Adjustable aluminum laptop stand with ventilation. Compatible with 10-17 inch laptops. Improves posture and cooling.", 899.0, 1799.0, 4.6f, 156, 1, "laptop_stand", 50),
        Product(5, "Wireless Charger Pad", "15W fast wireless charging pad with LED indicator. Compatible with all Qi-enabled devices. Slim and portable design.", 599.0, 1199.0, 4.2f, 445, 1, "charger", 50),
        Product(6, "USB-C Hub Multiport", "7-in-1 USB-C hub with HDMI, USB 3.0, SD card reader, and PD charging. Essential for modern laptops.", 1499.0, 2999.0, 4.7f, 278, 1, "usb_hub", 50),

        // Fashion
        Product(7, "Classic Denim Jacket", "Premium quality denim jacket with vintage wash. Features button closure, chest pockets, and adjustable waist tabs.", 1899.0, 3799.0, 4.4f, 167, 2, "denim_jacket", 50),
        Product(8, "Running Sneakers", "Lightweight responsive running shoes with breathable mesh upper and cushioned sole for maximum comfort.", 2299.0, 4599.0, 4.6f, 523, 2, "sneakers", 50),
        Product(9, "Casual Cotton T-Shirt", "100% organic cotton t-shirt with premium finish. Available in multiple colors. Perfect everyday wear.", 499.0, 999.0, 4.3f, 891, 2, "tshirt", 50),
        Product(10, "Leather Wallet", "Genuine leather bifold wallet with RFID protection. Multiple card slots and coin pocket.", 799.0, 1599.0, 4.5f, 334, 2, "wallet", 50),
        Product(11, "Aviator Sunglasses", "Classic aviator sunglasses with UV400 protection and polarized lenses. Lightweight metal frame.", 999.0, 1999.0, 4.4f, 267, 2, "sunglasses", 50),
        Product(12, "Canvas Backpack", "Durable canvas backpack with laptop compartment. Water-resistant with multiple pockets for organization.", 1299.0, 2599.0, 4.5f, 445, 2, "backpack", 50),

        // Home & Living
        Product(13, "Scented Candle Set", "Set of 3 luxury scented candles. Soy wax with essential oils. Long burning time of 45 hours each.", 699.0, 1399.0, 4.7f, 189, 3, "candles", 50),
        Product(14, "Throw Pillow Set", "Set of 2 decorative throw pillows with premium velvet cover. Includes removable inner cushion.", 899.0, 1799.0, 4.3f, 223, 3, "pillows", 50),
        Product(15, "Ceramic Plant Pot", "Minimalist ceramic plant pot with drainage hole and bamboo saucer. Perfect for indoor plants.", 449.0, 899.0, 4.5f, 156, 3, "plant_pot", 50),
        Product(16, "Wall Art Canvas", "Modern abstract wall art on premium canvas. Ready to hang with included hardware. 60x40cm.", 1499.0, 2999.0, 4.6f, 112, 3, "wall_art", 50),

        // Beauty
        Product(17, "Skincare Gift Set", "Complete skincare routine in a gift box. Includes cleanser, toner, serum, and moisturizer.", 1899.0, 3799.0, 4.8f, 345, 4, "skincare", 50),
        Product(18, "Perfume Collection", "Designer fragrance with notes of bergamot, jasmine, and sandalwood. 100ml eau de parfum.", 2499.0, 4999.0, 4.6f, 189, 4, "perfume", 50),
        Product(19, "Hair Styling Kit", "Professional hair styling kit with dryer, straightener, and curling wand. Ceramic coating for smooth results.", 1699.0, 3399.0, 4.4f, 234, 4, "hair_kit", 50),

        // Sports
        Product(20, "Yoga Mat Premium", "Non-slip eco-friendly yoga mat with carrying strap. 6mm thick for joint protection. 183x61cm.", 999.0, 1999.0, 4.5f, 567, 5, "yoga_mat", 50),
        Product(21, "Fitness Tracker Band", "Advanced fitness tracker with heart rate monitor, step counter, and sleep tracking. Water resistant.", 1499.0, 2999.0, 4.3f, 445, 5, "fitness_band", 50),
        Product(22, "Resistance Band Set", "Set of 5 resistance bands with different strengths. Includes carry bag, door anchor, and exercise guide.", 599.0, 1199.0, 4.6f, 678, 5, "resistance_bands", 50),

        // Books
        Product(23, "Bestseller Novel Collection", "Collection of 5 bestselling novels from top authors. Paperback edition with premium printing.", 999.0, 1999.0, 4.7f, 890, 6, "books_novel", 50),
        Product(24, "Self-Help Book Bundle", "Bundle of 3 top-rated self-help books. Includes productivity, mindset, and habits guides.", 749.0, 1499.0, 4.5f, 567, 6, "books_selfhelp", 50),

        // Toys
        Product(25, "Building Blocks Set", "500-piece creative building blocks set for children 6+. Compatible with major brands. STEM learning.", 1299.0, 2599.0, 4.8f, 345, 7, "blocks", 50),
        Product(26, "Remote Control Car", "High-speed RC car with 2.4GHz remote control. Rechargeable battery with 30-min runtime. 1:16 scale.", 1899.0, 3799.0, 4.4f, 234, 7, "rc_car", 50),

        // Grocery
        Product(27, "Organic Tea Collection", "Premium organic tea collection with 6 varieties. Includes green, black, herbal, and chai teas.", 549.0, 1099.0, 4.6f, 789, 8, "tea", 50),
        Product(28, "Healthy Snack Box", "Curated box of 12 healthy snacks including nuts, dried fruits, granola bars, and trail mix.", 799.0, 1599.0, 4.5f, 456, 8, "snack_box", 50)
    )

    fun getProductsByCategory(categoryId: Int): List<Product> {
        return products.filter { it.categoryId == categoryId }
    }

    fun getProductById(productId: Int): Product? {
        return products.find { it.id == productId }
    }

    fun getRecommendedProducts(): List<Product> {
        return products.shuffled().take(8)
    }

    fun getFlashDeals(): List<Product> {
        return products.filter { it.discount >= 40 }.shuffled().take(6)
    }

    fun getCategoryById(categoryId: Int): Category? {
        return categories.find { it.id == categoryId }
    }
}
