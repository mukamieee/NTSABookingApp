package com.example.ntsabookingapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ntsabookingapp.data.dao.TestCentreDao
import com.example.ntsabookingapp.data.model.TestCentre
import com.example.ntsabookingapp.data.model.User
import com.example.ntsabookingapp.data.model.Booking
import com.example.ntsabookingapp.data.model.TimeSlot
import com.example.ntsabookingapp.data.dao.UserDao
import com.example.ntsabookingapp.data.dao.TimeSlotDao
import com.example.ntsabookingapp.data.dao.BookingDao

@Database(entities = [TestCentre::class, User::class, TimeSlot::class, Booking::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun testCentreDao(): TestCentreDao
    abstract fun userDao(): UserDao
    abstract fun timeSlotDao(): TimeSlotDao
    abstract fun bookingDao(): BookingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ntsa_booking_db"
                )
                    .fallbackToDestructiveMigration()   // <-- FIXED
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

}