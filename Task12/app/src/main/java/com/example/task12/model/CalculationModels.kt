package com.example.task12.model

// Input parameters model
data class CalculationInput(
    val powerWatts: Float = 600f,
    val hoursPerDay: Float = 6f,
    val tariffPerKwh: Float = 0.15f,
    val efficiencyPercent: Float = 90f
)

// Computed output model
data class CalculationResult(
    val basicSingleParamKwh: Float = 0f,
    val dailyKwh: Float = 0f,
    val monthlyCost: Float = 0f,
    val effectiveWatts: Float = 0f,
    val weeklyTrend: List<Float> = emptyList()
)