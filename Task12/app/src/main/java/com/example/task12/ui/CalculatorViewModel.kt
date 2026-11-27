package com.example.task12.ui

import androidx.lifecycle.ViewModel
import com.example.task12.domain.EnergyCalculator
import com.example.task12.model.CalculationInput
import com.example.task12.model.CalculationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// UI-State bridge decoupling logic from Composables
class CalculatorViewModel(
    private val calculator: EnergyCalculator = EnergyCalculator()
) : ViewModel() {

    private val _inputState = MutableStateFlow(CalculationInput())
    val inputState: StateFlow<CalculationInput> = _inputState.asStateFlow()

    private val _resultState = MutableStateFlow(calculator.calculateDetailed(CalculationInput()))
    val resultState: StateFlow<CalculationResult> = _resultState.asStateFlow()

    // Update input parameters and trigger recalculation
    fun updateParameters(
        powerWatts: Float = _inputState.value.powerWatts,
        hoursPerDay: Float = _inputState.value.hoursPerDay,
        tariffPerKwh: Float = _inputState.value.tariffPerKwh,
        efficiencyPercent: Float = _inputState.value.efficiencyPercent
    ) {
        val newInput = CalculationInput(
            powerWatts = powerWatts,
            hoursPerDay = hoursPerDay,
            tariffPerKwh = tariffPerKwh,
            efficiencyPercent = efficiencyPercent
        )
        _inputState.value = newInput
        _resultState.update { calculator.calculateDetailed(newInput) }
    }
}