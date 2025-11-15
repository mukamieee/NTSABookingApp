package com.example.ntsabookingapp.data.repository

import androidx.lifecycle.LiveData
import com.example.ntsabookingapp.data.dao.TimeSlotDao
import com.example.ntsabookingapp.data.model.TimeSlot

class TimeSlotRepository(private val dao: TimeSlotDao) {

    suspend fun insert(slot: TimeSlot) = dao.insertTimeSlot(slot)
    suspend fun delete(slot: TimeSlot) = dao.deleteTimeSlot(slot)
    fun getSlotsForCentre(centreId: Int): LiveData<List<TimeSlot>> = dao.getSlotsForCentre(centreId)
    fun getAvailableSlots(): LiveData<List<TimeSlot>> = dao.getAvailableSlots()
}