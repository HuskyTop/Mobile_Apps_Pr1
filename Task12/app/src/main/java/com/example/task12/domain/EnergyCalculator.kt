package com.example.task12.domain

import com.example.task12.model.CalculationInput
import com.example.task12.model.CalculationResult

// Isolated calculation logic for scalability and testing
class EnergyCalculator {

    // Single-parameter calculation (24h baseline)
    fun calculateBasicDailyKwh(powerWatts: Float): Float {
        return (powerWatts * 24f) / 1000f
    }

    // Multi-parameter calculation with efficiency, cost, and trend data
    fun calculateDetailed(input: CalculationInput): CalculationResult {
        val basicKwh = calculateBasicDailyKwh(input.powerWatts)
        val efficiencyFactor = (input.efficiencyPercent / 100f).coerceIn(0.1f, 1.0f)
        val effectiveWatts = input.powerWatts * efficiencyFactor
        val dailyKwh = (effectiveWatts * input.hoursPerDay) / 1000f
        val monthlyCost = dailyKwh * 30f * input.tariffPerKwh

        // 7-day cumulative consumption series for chart rendering
        val trend = (1..7).map { day -> dailyKwh * day }

        return CalculationResult(
            basicSingleParamKwh = basicKwh,
            dailyKwh = dailyKwh,
            monthlyCost = monthlyCost,
            effectiveWatts = effectiveWatts,
            weeklyTrend = trend
        )
    }
}