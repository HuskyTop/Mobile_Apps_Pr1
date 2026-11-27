package com.example.task13.logic

// Device operating modes
enum class UnitMode {
    STANDBY,
    ACTIVE,
    BOOST,
    DIAGNOSTIC
}

// UI state model
data class UnitUiState(
    val title: String = "Control Unit #13",
    val statusText: String = "System is in standby mode",
    val mode: UnitMode = UnitMode.STANDBY,
    val powerLevel: Int = 20,
    val actionCount: Int = 0
)

// Business logic for state transitions
class DeviceLogic {

    fun togglePower(current: UnitUiState): UnitUiState {
        val nextActive = current.mode == UnitMode.STANDBY
        return if (nextActive) {
            current.copy(
                mode = UnitMode.ACTIVE,
                statusText = "Unit active: normal operation",
                powerLevel = 65,
                actionCount = current.actionCount + 1
            )
        } else {
            current.copy(
                mode = UnitMode.STANDBY,
                statusText = "System is in standby mode",
                powerLevel = 20,
                actionCount = current.actionCount + 1
            )
        }
    }

    fun enableBoost(current: UnitUiState): UnitUiState {
        return current.copy(
            mode = UnitMode.BOOST,
            statusText = "Boost mode: maximum output",
            powerLevel = 100,
            actionCount = current.actionCount + 1
        )
    }

    fun runDiagnostics(current: UnitUiState): UnitUiState {
        return current.copy(
            mode = UnitMode.DIAGNOSTIC,
            statusText = "Diagnostics complete: all sensors OK",
            powerLevel = 45,
            actionCount = current.actionCount + 1
        )
    }

    fun reset(current: UnitUiState): UnitUiState {
        return UnitUiState(actionCount = current.actionCount + 1)
    }
}