package com.bmai.sohel.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bmi_history")
data class BmiRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val height: Float,
    val weight: Float,
    val bmi: Float,
    val category: String,
    val date: Long = System.currentTimeMillis(),
    val isMetric: Boolean = true
)
