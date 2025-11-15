package com.example.ntsabookingapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.ntsabookingapp.data.database.AppDatabase
import com.example.ntsabookingapp.data.model.TimeSlot
import com.example.ntsabookingapp.data.repository.TimeSlotRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TimeSlotViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TimeSlotRepository

    init {
        val dao = AppDatabase.getDatabase(application).timeSlotDao()
        repository = TimeSlotRepository(dao)
    }

    fun insert(slot: TimeSlot) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(slot)
    }

    fun delete(slot: TimeSlot) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(slot)
    }

    fun getSlotsForCentre(centreId: Int): LiveData<List<TimeSlot>> {
        return repository.getSlotsForCentre(centreId)
    }

    fun getAvailableSlots(): LiveData<List<TimeSlot>> {
        return repository.getAvailableSlots()
    }
}