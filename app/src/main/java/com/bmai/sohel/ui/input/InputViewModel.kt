package com.bmai.sohel.ui.input

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.bmai.sohel.data.AppDatabase
import com.bmai.sohel.data.BmiRecord
import kotlinx.coroutines.launch

class InputViewModel(application: Application) : AndroidViewModel(application) {
    private val bmiDao = AppDatabase.getDatabase(application).bmiDao()

    fun saveRecord(height: Float, weight: Float, bmi: Float, category: String, isMetric: Boolean) {
        viewModelScope.launch {
            val record = BmiRecord(
                height = height,
                weight = weight,
                bmi = bmi,
                category = category,
                isMetric = isMetric
            )
            bmiDao.insertRecord(record)
        }
    }
}
