package com.how.selfhealthrecording.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_records")
data class HealthRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String, // YYYY-MM-DD
    val weight: Float? = null,
    val height: Float? = null,
    val bloodPressureSystolic: Int? = null,
    val bloodPressureDiastolic: Int? = null,
    val heartRate: Int? = null,
    val bloodSugar: Float? = null,
    val waterIntake: Float? = null,
    val steps: Int? = null,
    val sleepHours: Float? = null,
    val notes: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)