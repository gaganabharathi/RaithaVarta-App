package com.example.raithavarta

import android.content.Intent // Add this import!
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private var tips: List<FarmingTip>,
    private val onFavoriteClick: (FarmingTip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.textTitle)
        val description: TextView = view.findViewById(R.id.textDescription)
        val details: TextView = view.findViewById(R.id.textDetails)
        val favBtn: ImageView = view.findViewById(R.id.btnFavorite)
        val tipImage: ImageView = view.findViewById(R.id.tipImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip_card, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]

        holder.title.text = tip.title
        holder.description.text = tip.description
        holder.details.text = tip.details
        holder.tipImage.setImageResource(tip.imageRes)

        // Favorite Button logic
        val icon = if (tip.isFavorite) R.drawable.ic_star_filled else R.drawable.ic_star_outline
        holder.favBtn.setImageResource(icon)

        holder.favBtn.setOnClickListener {
            tip.isFavorite = !tip.isFavorite
            notifyItemChanged(position)
            onFavoriteClick(tip)
        }

        // --- ADD THIS PART FOR THE DETAIL SCREEN ---
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("TIP_TITLE", tip.title)
                putExtra("TIP_DESC", tip.description)
                putExtra("TIP_DETAILS", tip.details)
                putExtra("TIP_IMAGE", tip.imageRes)
                putExtra("TIP_TITLE_KN", tip.titleKn)
                putExtra("TIP_DESC_KN", tip.descriptionKn)
                putExtra("TIP_DETAILS_KN", tip.detailsKn)
                putExtra("TIP_IMAGE", tip.imageRes)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = tips.size

    fun updateData(newTips: List<FarmingTip>) {
        this.tips = newTips
        notifyDataSetChanged()
    }
}