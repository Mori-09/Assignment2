package com.example.week8recyclercardlab.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.week8recyclercardlab.databinding.ItemFitnessCardBinding
import com.example.week8recyclercardlab.model.FitnessEntity

class FitnessRoomAdapter(
    private var items: List<FitnessEntity>,
    private val onInfoClick: (FitnessEntity) -> Unit,
    private val onCardClick: (FitnessEntity) -> Unit
) : RecyclerView.Adapter<FitnessRoomAdapter.VH>() {

    inner class VH(val binding: ItemFitnessCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemFitnessCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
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

    override fun getItemCount() = items.size

    fun submit(newItems: List<FitnessEntity>) {
        items = newItems
        notifyDataSetChanged() // fine for Week 8; later you can upgrade to DiffUtil
    }
}
