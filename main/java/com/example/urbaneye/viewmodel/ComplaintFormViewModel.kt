package com.example.urbaneye.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.repository.ComplaintFormRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ComplaintFormViewModel : ViewModel() {

    private val repository = ComplaintFormRepository()

    private val _citizenName = MutableStateFlow("")

    val citizenName: StateFlow<String> = _citizenName

    private val _date = MutableStateFlow(repository.getCurrentDate())

    val date: StateFlow<String> = _date

    init {

        loadCitizen()

    }

    private fun loadCitizen() {

        viewModelScope.launch {

            _citizenName.value = repository.getCitizenName()

        }

    }

}