package com.example.week8recyclercardlab.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fitness")
data class FitnessEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val calories: Int,
    val durationMin: Int,
    val imageRes: Int
)
