package com.how.selfhealthrecording.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.how.selfhealthrecording.data.local.HealthDatabase
import com.how.selfhealthrecording.data.local.HealthRecord
import com.how.selfhealthrecording.data.model.HealthSummary
import com.how.selfhealthrecording.data.repository.HealthRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HealthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: HealthRepository
    val allRecords: StateFlow<List<HealthRecord>>
    
    private val _selectedRecord = MutableStateFlow<HealthRecord?>(null)
    val selectedRecord: StateFlow<HealthRecord?> = _selectedRecord.asStateFlow()
    
    init {
        val dao = HealthDatabase.getDatabase(application).healthRecordDao()
        repository = HealthRepository(dao)
        allRecords = repository.allRecords
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }
    
    fun loadRecord(id: Long) {
        viewModelScope.launch {
            _selectedRecord.value = repository.getRecordById(id)
        }
    }
    
    fun clearSelectedRecord() {
        _selectedRecord.value = null
    }
    
    fun saveRecord(record: HealthRecord, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            if (record.id == 0L) {
                repository.insert(record)
            } else {
                repository.update(record)
            }
            onSuccess()
        }
    }
    
    fun deleteRecord(id: Long, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            repository.deleteById(id)
            onSuccess()
        }
    }
    
    fun getHealthSummary(): StateFlow<HealthSummary> {
        return allRecords.map { records ->
            if (records.isEmpty()) {
                HealthSummary()
            } else {
                val last7Days = records.take(7)
                HealthSummary(
                    avgWeight = last7Days.mapNotNull { it.weight }.average().takeIf { !it.isNaN() }?.toFloat(),
                    avgHeartRate = last7Days.mapNotNull { it.heartRate }.average().takeIf { !it.isNaN() }?.toInt(),
                    avgSleepHours = last7Days.mapNotNull { it.sleepHours }.average().takeIf { !it.isNaN() }?.toFloat(),
                    totalSteps = last7Days.mapNotNull { it.steps }.sum(),
                    avgWaterIntake = last7Days.mapNotNull { it.waterIntake }.average().takeIf { !it.isNaN() }?.toFloat()
                )
            }
        }.stateIn(viewModelScope, SharingStarted.Lazily, HealthSummary())
    }
}