package com.how.selfhealthrecording.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.how.selfhealthrecording.data.local.HealthRecord
import com.how.selfhealthrecording.presentation.viewmodel.HealthViewModel

@Composable
fun HomeScreen(
    viewModel: HealthViewModel,
    onRecordClick: (Long) -> Unit
) {
    val records by viewModel.allRecords.collectAsState()
    
    if (records.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(
                    Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    "No health records yet",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    "Tap + to add your first record",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(records, key = { it.id }) { record ->
                HealthRecordCard(
                    record = record,
                    onClick = { onRecordClick(record.id) }
                )
            }
        }
    }
}

@Composable
fun HealthRecordCard(
    record: HealthRecord,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = record.date,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                record.weight?.let {
                    MetricChip("⚖️ ${it}kg")
                }
                record.heartRate?.let {
                    MetricChip("❤️ ${it}bpm")
                }
                record.bloodPressureSystolic?.let { sys ->
                    record.bloodPressureDiastolic?.let { dia ->
                        MetricChip("🩸 $sys/$dia")
                    }
                }
                record.steps?.let {
                    MetricChip("👟 $it")
                }
                record.sleepHours?.let {
                    MetricChip("😴 ${it}h")
                }
                record.waterIntake?.let {
                    MetricChip("💧 ${it}L")
                }
            }
            
            record.notes?.takeIf { it.isNotBlank() }?.let {
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun MetricChip(text: String) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}