package com.how.selfhealthrecording.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthRecordDao {
    @Query("SELECT * FROM health_records ORDER BY timestamp DESC")
    fun getAllRecords(): Flow<List<HealthRecord>>
    
    @Query("SELECT * FROM health_records WHERE id = :id")
    suspend fun getRecordById(id: Long): HealthRecord?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: HealthRecord): Long
    
    @Update
    suspend fun update(record: HealthRecord)
    
    @Delete
    suspend fun delete(record: HealthRecord)
    
    @Query("DELETE FROM health_records WHERE id = :id")
    suspend fun deleteById(id: Long)
}