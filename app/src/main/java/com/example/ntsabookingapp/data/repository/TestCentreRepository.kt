package com.example.ntsabookingapp.data.repository

import androidx.lifecycle.LiveData
import com.example.ntsabookingapp.data.dao.TestCentreDao
import com.example.ntsabookingapp.data.model.TestCentre

class TestCentreRepository(private val testCentreDao: TestCentreDao) {

    val allTestCentres: LiveData<List<TestCentre>> = testCentreDao.getAllTestCentres()

    suspend fun insert(testCentre: TestCentre) {
        testCentreDao.insertTestCentre(testCentre)
    }

    suspend fun update(testCentre: TestCentre) {
        testCentreDao.updateTestCentre(testCentre)
    }

    suspend fun delete(testCentre: TestCentre) {
        testCentreDao.deleteTestCentre(testCentre)
    }

    fun getAllCentres(): LiveData<List<TestCentre>> = testCentreDao.getAllCentres()
}