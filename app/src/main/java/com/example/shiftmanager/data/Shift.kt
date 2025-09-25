package com.example.shiftmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Shift(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateJalali: String,
    val shiftType: String,
    val startTime: String?,
    val endTime: String?,
    val wakeUpTime: String?
)
