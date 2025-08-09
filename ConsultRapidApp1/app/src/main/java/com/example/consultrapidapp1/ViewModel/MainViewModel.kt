package com.example.consultrapidapp1.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.consultrapidapp1.Model.DoctorsModel
import com.example.consultrapidapp1.Repository.MainRepository

class MainViewModel() : ViewModel() {

    private val repository = MainRepository()

    fun loadDoctors(): LiveData<MutableList<DoctorsModel>> {
        return repository.load()
    }
}