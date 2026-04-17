package com.maksimova.lab3mobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.maksimova.lab3mobile.data.Tip

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardView)
        val dayNumber: TextView = itemView.findViewById(R.id.tvDayNumber)
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val shortDescription: TextView = itemView.findViewById(R.id.tvShortDescription)
        val image: ImageView = itemView.findViewById(R.id.ivTipImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        val dayPrefix = holder.itemView.context.getString(R.string.day_prefix)
        holder.dayNumber.text = "$dayPrefix ${tip.dayNumber}"
        holder.title.text = tip.title
        holder.shortDescription.text = tip.shortDescription
        holder.image.setImageResource(tip.imageResId)

        holder.cardView.setOnClickListener {
            onItemClick(tip)
        }
    }

    override fun getItemCount(): Int = tips.size
}