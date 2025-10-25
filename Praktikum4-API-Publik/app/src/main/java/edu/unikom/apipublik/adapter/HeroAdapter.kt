package edu.unikom.apipublik.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.unikom.apipublik.R

class HeroAdapter(
    private val items: MutableList<Pair<String, Any?>> = mutableListOf()
) : RecyclerView.Adapter<HeroAdapter.PowerViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PowerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_content, parent, false)
        return PowerViewHolder(view)
    }

    override fun onBindViewHolder(holder: PowerViewHolder, position: Int) {
        val (key, value) = items[position]
        holder.tvPower.text = "$key = ${value?.toString() ?: "-"}"
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newStats: List<Pair<String, Any?>>) {
        items.clear()
        items.addAll(newStats)
        notifyDataSetChanged()
    }

    class PowerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvPower: TextView = itemView.findViewById(R.id.txt_power)
    }
}