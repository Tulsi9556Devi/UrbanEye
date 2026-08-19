package com.example.urbaneye.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.repository.TrackingRepository
import kotlinx.coroutines.launch

class TrackingViewModel : ViewModel() {

    private val repository = TrackingRepository()

    var complaints by mutableStateOf<List<Complaint>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    init {

        loadComplaints()

    }

    fun loadComplaints() {

        viewModelScope.launch {

            isLoading = true

            repository.getMyComplaints()

                .onSuccess {

                    complaints = it

                    isLoading = false

                }

                .onFailure {

                    error = it.localizedMessage

                    isLoading = false

                }

        }

    }

}