package com.bmai.sohel.ui.history

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.bmai.sohel.data.AppDatabase
import com.bmai.sohel.data.BmiRecord
import kotlinx.coroutines.launch

class HistoryViewModel(application: Application) : AndroidViewModel(application) {
    private val bmiDao = AppDatabase.getDatabase(application).bmiDao()
    val allRecords: LiveData<List<BmiRecord>> = bmiDao.getAllRecords()

    fun deleteRecord(record: BmiRecord) {
        viewModelScope.launch {
            bmiDao.deleteRecord(record)
        }
    }

    fun deleteAll() {
        viewModelScope.launch {
            bmiDao.deleteAll()
        }
    }
}
