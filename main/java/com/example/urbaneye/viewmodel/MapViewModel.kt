package com.example.urbaneye.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.FirebaseMapService
import com.example.urbaneye.data.repository.MapRepository
import kotlinx.coroutines.launch

class MapViewModel : ViewModel() {

    private val repository = MapRepository(

        FirebaseMapService()

    )

    var complaints by mutableStateOf<List<Complaint>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {

        loadComplaints()

    }

    fun loadComplaints() {

        viewModelScope.launch {

            repository.getComplaints()

                .onSuccess {

                    complaints = it

                }

            isLoading = false

        }

    }

}