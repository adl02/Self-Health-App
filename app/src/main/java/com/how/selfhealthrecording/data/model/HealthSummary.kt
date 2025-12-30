package com.how.selfhealthrecording.data.model

data class HealthSummary(
    val avgWeight: Float? = null,
    val avgHeartRate: Int? = null,
    val avgSleepHours: Float? = null,
    val totalSteps: Int? = null,
    val avgWaterIntake: Float? = null
)