package com.example.week8recyclercardlab

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.week8recyclercardlab.databinding.ActivityMainBinding
import com.example.week8recyclercardlab.ui.FitnessRoomAdapter
import com.example.week8recyclercardlab.ui.FitnessViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm: FitnessViewModel by viewModels() // gets AndroidViewModel automatically
    private lateinit var roomAdapter: FitnessRoomAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1) RecyclerView + adapter (empty first)
        roomAdapter = FitnessRoomAdapter(
            emptyList(),
            onInfoClick = { item ->
                Toast.makeText(this, "${item.title}: ~${item.calories} kcal", Toast.LENGTH_SHORT).show()
            },
            onCardClick = { item ->
                Toast.makeText(this, "Open details for ${item.title}", Toast.LENGTH_SHORT).show()
            }
        )

        binding.recyclerFitness.layoutManager = LinearLayoutManager(this)
        binding.recyclerFitness.adapter = roomAdapter
        binding.recyclerFitness.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )

        // 2) Observe DB list; whenever DB changes, update UI
        vm.items.observe(this) { list ->
            roomAdapter.submit(list)
        }

        // 3) Seed the DB once so you see data immediately
        vm.seed()
    }
}
