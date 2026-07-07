package com.example.bmicalculator.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.bmicalculator.model.BmiRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface BmiDao {
    @Query("SELECT * FROM bmi_records ORDER BY timestamp DESC")
    fun getAllRecords(): Flow<List<BmiRecord>>

    @Insert
    suspend fun insertRecord(record: BmiRecord)

    @Query("DELETE FROM bmi_records")
    suspend fun deleteAll()
}
