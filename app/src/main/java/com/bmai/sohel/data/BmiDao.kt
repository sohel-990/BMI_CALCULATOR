package com.bmai.sohel.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface BmiDao {
    @Query("SELECT * FROM bmi_history ORDER BY date DESC")
    fun getAllRecords(): LiveData<List<BmiRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: BmiRecord)

    @Delete
    suspend fun deleteRecord(record: BmiRecord)

    @Query("DELETE FROM bmi_history")
    suspend fun deleteAll()
}
