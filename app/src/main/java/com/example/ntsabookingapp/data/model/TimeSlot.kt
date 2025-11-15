package com.example.ntsabookingapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "time_slots")
data class TimeSlot(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val centreId: Int, // FK reference to TestCentre
    val date: String,  // e.g., "2025-11-15"
    val time: String,  // e.g., "10:00 AM"
    val isBooked: Boolean = false
)