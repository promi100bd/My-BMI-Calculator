package com.example.bmicalculator.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bmi_records")
data class BmiRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val weight: Float,
    val height: Float, // in cm
    val bmi: Float,
    val category: String,
    val timestamp: Long = System.currentTimeMillis(),
    val gender: String,
    val age: Int
)
