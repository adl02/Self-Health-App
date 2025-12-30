package com.how.selfhealthrecording.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.how.selfhealthrecording.presentation.viewmodel.HealthViewModel

sealed class Screen {
    object Home : Screen()
    data class AddEdit(val recordId: Long?) : Screen()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthTrackerApp(viewModel: HealthViewModel) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }
    var showSummary by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            if (currentScreen is Screen.Home) {
                TopAppBar(
                    title = { Text("Health Tracker") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    actions = {
                        if (currentScreen == Screen.Home) {
                            IconButton(onClick = { showSummary = true }) {
                                Icon(
                                    Icons.Default.Assessment,
                                    contentDescription = "View Summary",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                )
            }
        },
        floatingActionButton = {
            if (currentScreen == Screen.Home) {
                FloatingActionButton(
                    onClick = { currentScreen = Screen.AddEdit(null) },
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(Icons.Default.Add, "Add Record")
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (val screen = currentScreen) {
                Screen.Home -> {
                    HomeScreen(
                        viewModel = viewModel,
                        onRecordClick = { id ->
                            viewModel.loadRecord(id)
                            currentScreen = Screen.AddEdit(id)
                        }
                    )
                }
                is Screen.AddEdit -> {
                    AddEditScreen(
                        viewModel = viewModel,
                        recordId = screen.recordId,
                        onNavigateBack = {
                            viewModel.clearSelectedRecord()
                            currentScreen = Screen.Home
                        }
                    )
                }
            }
        }
        
        if (showSummary) {
            SummaryDialog(
                viewModel = viewModel,
                onDismiss = { showSummary = false }
            )
        }
    }
}