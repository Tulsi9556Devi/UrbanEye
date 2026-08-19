package com.example.urbaneye.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Admin
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.AdminFirestoreService
import com.example.urbaneye.data.remote.FirebaseComplaintService
import com.example.urbaneye.data.repository.AdminRepository
import com.example.urbaneye.data.repository.ComplaintRepository
import kotlinx.coroutines.launch

class AdminDashboardViewModel : ViewModel() {

    private val adminRepository =
        AdminRepository(
            AdminFirestoreService()
        )

    private val complaintRepository =
        ComplaintRepository(
            FirebaseComplaintService()
        )

    var admin by mutableStateOf<Admin?>(null)
        private set

    var complaints by mutableStateOf<List<Complaint>>(emptyList())
        private set

    var pending by mutableIntStateOf(0)
        private set

    var assigned by mutableIntStateOf(0)
        private set

    var resolved by mutableIntStateOf(0)
        private set

    var loading by mutableStateOf(true)
        private set

    init {
        loadDashboard()
    }

    fun loadDashboard() {

        viewModelScope.launch {

            loading = true

            admin =
                adminRepository.getCurrentAdmin()

            complaints =
                complaintRepository.getAllComplaints()

            pending =
                complaints.count {
                    it.status == "Pending"
                }

            assigned =
                complaints.count {
                    it.status == "Assigned"
                }

            resolved =
                complaints.count {
                    it.status == "Resolved"
                }

            loading = false

        }

    }

}