package com.example.ntsabookingapp.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.ntsabookingapp.data.database.AppDatabase
import com.example.ntsabookingapp.data.model.Booking
import com.example.ntsabookingapp.data.repository.BookingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BookingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookingRepository

    // ADMIN: Live list of all bookings
    val allBookings: LiveData<List<Booking>>

    init {
        val dao = AppDatabase.getDatabase(application).bookingDao()
        repository = BookingRepository(dao)

        // Connect LiveData from DAO → ViewModel
        allBookings = repository.getAllBookings()
    }

    /**
     * Check if applicant can book (only 1 booking allowed)
     */
    fun canBook(username: String): LiveData<Boolean> {
        val result = MutableLiveData<Boolean>()
        viewModelScope.launch(Dispatchers.IO) {
            val existing = repository.getBookingForApplicant(username)
            result.postValue(existing == null)
        }
        return result
    }

    /**
     * Insert booking only if user does not already have one
     */
    fun bookSlot(booking: Booking) = viewModelScope.launch(Dispatchers.IO) {
        val existing = repository.getBookingForApplicant(booking.applicantUsername)
        if (existing == null) {
            repository.insert(booking)
        }
    }

    suspend fun getBookingForApplicant(username: String): Booking? {
        return repository.getBookingForApplicant(username)
    }
}