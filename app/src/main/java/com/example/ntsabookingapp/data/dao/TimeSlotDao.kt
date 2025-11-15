package com.example.ntsabookingapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.ntsabookingapp.data.model.TimeSlot

@Dao
interface TimeSlotDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimeSlot(slot: TimeSlot)

    @Delete
    suspend fun deleteTimeSlot(slot: TimeSlot)

    @Query("SELECT * FROM time_slots WHERE centreId = :centreId ORDER BY date, time ASC")
    fun getSlotsForCentre(centreId: Int): LiveData<List<TimeSlot>>

    @Query("SELECT * FROM time_slots WHERE isBooked = 0 ORDER BY date, time ASC")
    fun getAvailableSlots(): LiveData<List<TimeSlot>>
}