package com.example.shiftmanager.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shiftmanager.repo.ShiftRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ShiftViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = ShiftRepository(application)

    fun addShift(date: String, type: String, start: String?, end: String?, wake: String?, onDone: (Long)->Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val id = repo.insertShift(com.example.shiftmanager.data.Shift(dateJalali = date, shiftType = type, startTime = start, endTime = end, wakeUpTime = wake))
            onDone(id)
        }
    }

    fun updateShift(shift: com.example.shiftmanager.data.Shift) {
        viewModelScope.launch(Dispatchers.IO) { repo.updateShift(shift) }
    }

    fun deleteShift(shift: com.example.shiftmanager.data.Shift) {
        viewModelScope.launch(Dispatchers.IO) { repo.deleteShift(shift) }
    }

    fun addOvertime(date: String, minutes: Int, onDone: ()->Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.insertOvertime(com.example.shiftmanager.data.Overtime(dateJalali = date, minutes = minutes, note = null))
            onDone()
        }
    }

    fun getMonthlyOvertimeSum(prefix: String, callback: (Int)->Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val sum = repo.monthlyOvertimeSum(prefix)
            callback(sum)
        }
    }
}
