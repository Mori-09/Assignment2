package com.example.week8recyclercardlab.ui

import android.app.Application
import androidx.lifecycle.*
import com.example.week8recyclercardlab.R
import com.example.week8recyclercardlab.data.AppDatabase
import com.example.week8recyclercardlab.model.FitnessEntity
import kotlinx.coroutines.launch

class FitnessViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.get(app).fitnessDao()

    // LiveData list from the DB
    val items: LiveData<List<FitnessEntity>> = dao.getAll()

    // Seed once (clear and insert sample)
    fun seed() = viewModelScope.launch {
        dao.clear()
        dao.insertAll(
            listOf(
                FitnessEntity(title = "Running",   calories = 300, durationMin = 30, imageRes = R.drawable.ic_run),
                FitnessEntity(title = "Yoga Flow", calories = 150, durationMin = 45, imageRes = R.drawable.ic_yoga),
                FitnessEntity(title = "Cycling",   calories = 260, durationMin = 40, imageRes = R.drawable.ic_cycle)
            )
        )
    }
}
