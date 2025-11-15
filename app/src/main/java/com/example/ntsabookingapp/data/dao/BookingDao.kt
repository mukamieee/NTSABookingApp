package com.example.ntsabookingapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.ntsabookingapp.data.model.Booking
import androidx.lifecycle.LiveData

@Dao
interface BookingDao {

    @Insert
    suspend fun insertBooking(booking: Booking)

    // For applicant: get list (LiveData)
    @Query("SELECT * FROM bookings WHERE applicantUsername = :username")
    fun getBookingsForUserLive(username: String): LiveData<List<Booking>>

    // For applicant: check if they have ONE booking (suspend)
    @Query("SELECT * FROM bookings WHERE applicantUsername = :username LIMIT 1")
    suspend fun getSingleBookingForUser(username: String): Booking?

    // Admin: get all bookings
    @Query("SELECT * FROM bookings")
    fun getAllBookings(): LiveData<List<Booking>>
}