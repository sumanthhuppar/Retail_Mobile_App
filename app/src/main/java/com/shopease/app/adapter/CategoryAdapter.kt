package com.shopease.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.shopease.app.R
import com.shopease.app.model.Category

class CategoryAdapter(
    private val categories: List<Category>,
    private val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private val categoryIcons = mapOf(
        "ic_electronics" to "📱",
        "ic_fashion" to "👕",
        "ic_home" to "🏠",
        "ic_beauty" to "💄",
        "ic_sports" to "⚽",
        "ic_books" to "📚",
        "ic_toys" to "🧸",
        "ic_grocery" to "🛒"
    )

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: TextView = itemView.findViewById(R.id.tvCategoryIcon)
        val name: TextView = itemView.findViewById(R.id.tvCategoryName)

        init {
            itemView.setOnClickListener {
                onCategoryClick(categories[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.icon.text = categoryIcons[category.iconResName] ?: "📦"
        holder.name.text = category.name
    }

    override fun getItemCount(): Int = categories.size
}
