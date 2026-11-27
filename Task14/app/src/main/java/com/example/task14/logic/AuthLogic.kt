package com.example.task14.logic

// Authentication screen modes
enum class AuthMode {
    LOGIN,
    REGISTER
}

// Form state model
data class AuthUiState(
    val mode: AuthMode = AuthMode.LOGIN,
    val fullName: String = "",
    val email: String = "",
    val login: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isLoading: Boolean = false
)

// Validation and authentication business logic
class AuthLogic {

    // Basic non-empty check for dynamic button state
    fun hasRequiredFields(state: AuthUiState): Boolean {
        return if (state.mode == AuthMode.LOGIN) {
            state.login.isNotBlank() && state.password.isNotBlank()
        } else {
            state.fullName.isNotBlank() &&
                    state.email.isNotBlank() &&
                    state.login.isNotBlank() &&
                    state.password.isNotBlank() &&
                    state.confirmPassword.isNotBlank()
        }
    }

    // Detailed input validation returning error message or null if valid
    fun validate(state: AuthUiState): String? {
        if (!hasRequiredFields(state)) {
            return "All fields must be filled"
        }
        if (state.login.trim().length < 3) {
            return "Login must contain at least 3 characters"
        }
        if (state.mode == AuthMode.REGISTER) {
            if (state.fullName.trim().length < 2) {
                return "Enter a valid full name"
            }
            if (!state.email.contains("@") || !state.email.contains(".")) {
                return "Invalid email format"
            }
        }
        if (state.password.length < 6) {
            return "Password must be at least 6 characters"
        }
        if (state.mode == AuthMode.REGISTER && state.password != state.confirmPassword) {
            return "Passwords do not match"
        }
        return null
    }
}