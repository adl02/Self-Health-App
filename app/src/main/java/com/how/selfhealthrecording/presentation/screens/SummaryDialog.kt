package com.how.selfhealthrecording.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.how.selfhealthrecording.presentation.viewmodel.HealthViewModel

@Composable
fun SummaryDialog(
    viewModel: HealthViewModel,
    onDismiss: () -> Unit
) {
    val summary by viewModel.getHealthSummary().collectAsState()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "📊 7-Day Health Summary",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                summary.avgWeight?.let {
                    SummaryRow("⚖️ Avg Weight", "${String.format("%.1f", it)} kg")
                }
                summary.avgHeartRate?.let {
                    SummaryRow("❤️ Avg Heart Rate", "$it bpm")
                }
                summary.avgSleepHours?.let {
                    SummaryRow("😴 Avg Sleep", "${String.format("%.1f", it)} hours")
                }
                summary.totalSteps?.let {
                    SummaryRow("👟 Total Steps", "$it")
                }
                summary.avgWaterIntake?.let {
                    SummaryRow("💧 Avg Water", "${String.format("%.1f", it)} L")
                }

                if (summary.avgWeight == null && summary.avgHeartRate == null &&
                    summary.avgSleepHours == null && summary.totalSteps == null &&
                    summary.avgWaterIntake == null) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            "No data available for the last 7 days. Start tracking your health today!",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun SummaryRow(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                label,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                value,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}