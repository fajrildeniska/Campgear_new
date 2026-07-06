package com.tugas.campgear.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tugas.campgear.database.DatabaseHelper
import com.tugas.campgear.model.AlatCamping

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = DatabaseHelper(application)

    private val _listAlat = MutableLiveData<List<AlatCamping>>()
    val listAlat: LiveData<List<AlatCamping>> get() = _listAlat

    fun fetchAlatCamping() {
        _listAlat.value = dbHelper.getAllAlat()
    }
}
