package com.example.ntsabookingapp.data.repository

import com.example.ntsabookingapp.data.dao.BookingDao
import com.example.ntsabookingapp.data.model.Booking

class BookingRepository(private val dao: BookingDao) {

    suspend fun insert(booking: Booking) = dao.insertBooking(booking)

    // LiveData version (for UI observation)
    fun getBookingsForUser(username: String) = dao.getBookingsForUserLive(username)

    // Suspend version (for checking if user already booked)
    suspend fun getBookingForApplicant(username: String): Booking? {
        return dao.getSingleBookingForUser(username)
    }

    // Admin view
    fun getAllBookings() = dao.getAllBookings()
}