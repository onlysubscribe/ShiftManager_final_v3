package com.example.shiftmanager.data

import androidx.room.*

@Dao
interface Dao {
    @Insert fun insertShift(shift: Shift): Long
    @Update fun updateShift(shift: Shift)
    @Delete fun deleteShift(shift: Shift)
    @Query("SELECT * FROM Shift WHERE dateJalali = :date ORDER BY id") fun shiftsForDate(date: String): List<Shift>
    @Query("SELECT * FROM Shift WHERE dateJalali BETWEEN :fromDate AND :toDate ORDER BY dateJalali") fun shiftsBetween(fromDate: String, toDate: String): List<Shift>

    @Insert fun insertOvertime(overtime: Overtime): Long
    @Query("SELECT SUM(minutes) FROM Overtime WHERE substr(dateJalali,1,7) = :monthPrefix") fun monthlyOvertimeSum(monthPrefix: String): Int?

    @Insert fun insertLeave(leave: Leave): Long
    @Query("SELECT * FROM Leave WHERE dateJalali = :date") fun leavesForDate(date: String): List<Leave>

    @Query("SELECT * FROM Shift") fun getAllShifts(): List<Shift>
    @Query("SELECT * FROM Overtime") fun getAllOvertime(): List<Overtime>
    @Query("SELECT * FROM Leave") fun getAllLeaves(): List<Leave>
}
