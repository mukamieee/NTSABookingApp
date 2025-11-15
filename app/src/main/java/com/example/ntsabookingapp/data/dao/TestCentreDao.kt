package com.example.ntsabookingapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*

import com.example.ntsabookingapp.data.model.TestCentre

@Dao
interface TestCentreDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestCentre(testCentre: TestCentre)

    @Update
    suspend fun updateTestCentre(testCentre: TestCentre)

    @Delete
    suspend fun deleteTestCentre(testCentre: TestCentre)

    @Query("SELECT * FROM test_centres ORDER BY name ASC")
    fun getAllTestCentres(): LiveData<List<TestCentre>>

    @Query("SELECT * FROM test_centres")
    fun getAllCentres(): LiveData<List<TestCentre>>
}