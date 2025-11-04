package com.example.week8recyclercardlab.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.week8recyclercardlab.databinding.ItemFitnessCardBinding
import com.example.week8recyclercardlab.model.FitnessItem

class FitnessAdapter(
    private val items: List<FitnessItem>,
    private val onInfoClick: (FitnessItem) -> Unit,
    private val onCardClick: (FitnessItem) -> Unit
) : RecyclerView.Adapter<FitnessAdapter.VH>() {

    inner class VH(val binding: ItemFitnessCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemFitnessCardBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        with(holder.binding) {
            imgIcon.setImageResource(item.imageRes)
            txtTitle.text = item.title
            txtSubtitle.text = "≈ ${item.calories} kcal • ${item.durationMin} min"

            root.setOnClickListener { onCardClick(item) }
            btnInfo.setOnClickListener { onInfoClick(item) }
        }
    }

    override fun getItemCount(): Int = items.size
}
