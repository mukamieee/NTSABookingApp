package com.example.ntsabookingapp.data.model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "test_centres")
data class TestCentre(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val location: String,
    val capacity: Int
)