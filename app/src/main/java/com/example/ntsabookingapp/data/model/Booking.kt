package com.example.ntsabookingapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val applicantUsername: String,
    val fullName: String,
    val vehicleType: String,
    val slotId: Int,
    val centreId: Int,
    val email: String? = null,
    val licenseType: String? = null,
    val bookedAt: String = System.currentTimeMillis().toString()
)