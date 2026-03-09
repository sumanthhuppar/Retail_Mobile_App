package com.shopease.app.adapter

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.shopease.app.R
import com.shopease.app.model.Banner

class BannerAdapter(
    private val banners: List<Banner>
) : RecyclerView.Adapter<BannerAdapter.BannerViewHolder>() {

    inner class BannerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvBannerTitle)
        val subtitle: TextView = itemView.findViewById(R.id.tvBannerSubtitle)
        val discount: TextView = itemView.findViewById(R.id.tvBannerDiscount)
        val shopNow: TextView = itemView.findViewById(R.id.tvShopNow)
        val container: View = itemView.findViewById(R.id.bannerContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_banner, parent, false)
        return BannerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        val banner = banners[position]
        holder.title.text = banner.title
        holder.subtitle.text = banner.subtitle
        holder.discount.text = banner.discount

        val gradient = GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.parseColor(banner.bgColorStart), Color.parseColor(banner.bgColorEnd))
        )
        gradient.cornerRadius = 32f
        holder.container.background = gradient
    }

    override fun getItemCount(): Int = banners.size
}
