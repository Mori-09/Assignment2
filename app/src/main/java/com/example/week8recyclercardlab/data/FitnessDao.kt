package com.example.week8recyclercardlab.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.week8recyclercardlab.model.FitnessEntity

@Dao
interface FitnessDao {

    @Query("SELECT * FROM fitness ORDER BY title ASC")
    fun getAll(): LiveData<List<FitnessEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<FitnessEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: FitnessEntity)

    @Delete
    suspend fun delete(item: FitnessEntity)

    @Query("DELETE FROM fitness")
    suspend fun clear()
}
