package com.example.ntsabookingapp.viewmodel


import android.app.Application
import androidx.lifecycle.*
import com.example.ntsabookingapp.data.database.AppDatabase
import com.example.ntsabookingapp.data.model.TestCentre
import com.example.ntsabookingapp.data.repository.TestCentreRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TestCentreViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TestCentreRepository
    val allTestCentres: LiveData<List<TestCentre>>

    init {
        val testCentreDao = AppDatabase.getDatabase(application).testCentreDao()
        repository = TestCentreRepository(testCentreDao)
        allTestCentres = repository.allTestCentres
    }

    fun insert(testCentre: TestCentre) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(testCentre)
    }

    fun update(testCentre: TestCentre) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(testCentre)
    }

    fun delete(testCentre: TestCentre) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(testCentre)
    }
}