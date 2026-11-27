package com.example.task13.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.task13.logic.DeviceLogic
import com.example.task13.logic.UnitMode
import com.example.task13.logic.UnitUiState

// Root composable managing state and adaptive layout
@Composable
fun DeviceControlScreen(modifier: Modifier = Modifier) {
    val logic = remember { DeviceLogic() }
    var uiState by remember { mutableStateOf(UnitUiState()) }

    // Adaptive container switching layout by screen width
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        val isWideScreen = maxWidth >= 600.dp

        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusVisualCard(
                    state = uiState,
                    modifier = Modifier.weight(1f)
                )
                ControlActionsPanel(
                    mode = uiState.mode,
                    onTogglePower = { uiState = logic.togglePower(uiState) },
                    onBoost = { uiState = logic.enableBoost(uiState) },
                    onDiagnose = { uiState = logic.runDiagnostics(uiState) },
                    onReset = { uiState = logic.reset(uiState) },
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                StatusVisualCard(
                    state = uiState,
                    modifier = Modifier.fillMaxWidth()
                )
                ControlActionsPanel(
                    mode = uiState.mode,
                    onTogglePower = { uiState = logic.togglePower(uiState) },
                    onBoost = { uiState = logic.enableBoost(uiState) },
                    onDiagnose = { uiState = logic.runDiagnostics(uiState) },
                    onReset = { uiState = logic.reset(uiState) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

// Header, dynamic image, and status display
@Composable
fun StatusVisualCard(
    state: UnitUiState,
    modifier: Modifier = Modifier
) {
    val statusIcon = when (state.mode) {
        UnitMode.STANDBY -> Icons.Default.Info
        UnitMode.ACTIVE -> Icons.Default.PlayArrow
        UnitMode.BOOST -> Icons.Default.Star
        UnitMode.DIAGNOSTIC -> Icons.Default.CheckCircle
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = state.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Mode image indicator
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    imageVector = statusIcon,
                    contentDescription = state.mode.name,
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer),
                    modifier = Modifier.size(44.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = state.statusText,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Power: ${state.powerLevel}%",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Actions: ${state.actionCount}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

// Button panel handling interactions via callback parameters
@Composable
fun ControlActionsPanel(
    mode: UnitMode,
    onTogglePower: () -> Unit,
    onBoost: () -> Unit,
    onDiagnose: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Primary toggle button
        ActionButton(
            text = if (mode == UnitMode.STANDBY) "Activate Unit" else "Set Standby",
            onClick = onTogglePower,
            modifier = Modifier.fillMaxWidth()
        )

        // Secondary action buttons arranged in Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionButton(
                text = "Boost",
                onClick = onBoost,
                modifier = Modifier.weight(1f)
            )
            ActionButton(
                text = "Diagnose",
                onClick = onDiagnose,
                modifier = Modifier.weight(1f)
            )
        }

        OutlinedButton(
            onClick = onReset,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(text = "Reset State")
        }
    }
}

// Reusable button component
@Composable
private fun ActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier.height(48.dp)
    ) {
        Text(text = text)
    }
}