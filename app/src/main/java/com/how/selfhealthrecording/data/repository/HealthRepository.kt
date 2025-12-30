package com.how.selfhealthrecording.data.repository

import com.how.selfhealthrecording.data.local.HealthRecord
import com.how.selfhealthrecording.data.local.HealthRecordDao
import kotlinx.coroutines.flow.Flow

class HealthRepository(private val dao: HealthRecordDao) {
    
    val allRecords: Flow<List<HealthRecord>> = dao.getAllRecords()
    
    suspend fun getRecordById(id: Long): HealthRecord? {
        return dao.getRecordById(id)
    }
    
    suspend fun insert(record: HealthRecord): Long {
        return dao.insert(record)
    }
    
    suspend fun update(record: HealthRecord) {
        dao.update(record)
    }
    
    suspend fun delete(record: HealthRecord) {
        dao.delete(record)
    }
    
    suspend fun deleteById(id: Long) {
        dao.deleteById(id)
    }
}