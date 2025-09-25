package com.example.shiftmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Overtime(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateJalali: String,
    val minutes: Int,
    val note: String?
)
