package com.example.shiftmanager.repo

import android.content.Context
import com.example.shiftmanager.data.AppDatabase
import com.example.shiftmanager.data.Shift
import com.example.shiftmanager.data.Overtime
import com.example.shiftmanager.data.Leave

class ShiftRepository(context: Context) {
    private val dao = AppDatabase.getInstance(context).dao()

    fun insertShift(shift: Shift) = dao.insertShift(shift)
    fun updateShift(shift: Shift) = dao.updateShift(shift)
    fun deleteShift(shift: Shift) = dao.deleteShift(shift)
    fun shiftsForDate(date: String) = dao.shiftsForDate(date)
    fun insertOvertime(o: Overtime) = dao.insertOvertime(o)
    fun monthlyOvertimeSum(monthPrefix: String) = dao.monthlyOvertimeSum(monthPrefix) ?: 0
}
