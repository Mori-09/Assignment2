package com.example.week8recyclercardlab.model  // <-- match your package

data class FitnessItem(
    val id: Int,
    val title: String,
    val calories: Int,    // estimated kcal per session
    val durationMin: Int, // e.g. 30 minutes
    val imageRes: Int     // R.drawable.ic_*
)
