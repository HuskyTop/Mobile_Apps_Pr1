package com.example.task14.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.task14.logic.AuthLogic
import com.example.task14.logic.AuthMode
import com.example.task14.logic.AuthUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Main authentication screen with adaptive layout and state handling
@Composable
fun AuthScreen(modifier: Modifier = Modifier) {
    val logic = remember { AuthLogic() }
    var state by remember { mutableStateOf(AuthUiState()) }
    val coroutineScope = rememberCoroutineScope()

    // Adaptive container limiting form width on wide screens
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        val isWide = maxWidth >= 600.dp

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .widthIn(max = if (isWide) 460.dp else 600.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    AuthHeader(mode = state.mode)

                    FormModeSwitcher(
                        currentMode = state.mode,
                        enabled = !state.isLoading,
                        onModeSelected = { selectedMode ->
                            state = AuthUiState(mode = selectedMode)
                        }
                    )

                    if (state.mode == AuthMode.REGISTER) {
                        AuthTextField(
                            value = state.fullName,
                            onValueChange = {
                                state = state.copy(fullName = it, errorMessage = null, successMessage = null)
                            },
                            label = "Full Name",
                            enabled = !state.isLoading
                        )

                        AuthTextField(
                            value = state.email,
                            onValueChange = {
                                state = state.copy(email = it, errorMessage = null, successMessage = null)
                            },
                            label = "Email",
                            enabled = !state.isLoading
                        )
                    }

                    AuthTextField(
                        value = state.login,
                        onValueChange = {
                            state = state.copy(login = it, errorMessage = null, successMessage = null)
                        },
                        label = "Login",
                        enabled = !state.isLoading
                    )

                    AuthTextField(
                        value = state.password,
                        onValueChange = {
                            state = state.copy(password = it, errorMessage = null, successMessage = null)
                        },
                        label = "Password",
                        enabled = !state.isLoading,
                        isPassword = true
                    )

                    if (state.mode == AuthMode.REGISTER) {
                        AuthTextField(
                            value = state.confirmPassword,
                            onValueChange = {
                                state = state.copy(confirmPassword = it, errorMessage = null, successMessage = null)
                            },
                            label = "Confirm Password",
                            enabled = !state.isLoading,
                            isPassword = true
                        )
                    }

                    AuthMessageBanner(
                        errorMessage = state.errorMessage,
                        successMessage = state.successMessage
                    )

                    AuthSubmitButton(
                        text = if (state.mode == AuthMode.LOGIN) "Sign In" else "Register",
                        enabled = logic.hasRequiredFields(state),
                        isLoading = state.isLoading,
                        onClick = {
                            val validationError = logic.validate(state)
                            if (validationError != null) {
                                state = state.copy(errorMessage = validationError, successMessage = null)
                            } else {
                                coroutineScope.launch {
                                    state = state.copy(isLoading = true, errorMessage = null, successMessage = null)
                                    delay(1200)
                                    val msg = if (state.mode == AuthMode.LOGIN) {
                                        "Welcome back, ${state.login}!"
                                    } else {
                                        "Account created for ${state.fullName}"
                                    }
                                    state = state.copy(isLoading = false, successMessage = msg)
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}