package com.example.urbaneye.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.FirebaseComplaintService
import com.example.urbaneye.data.remote.FirebaseSupportService
import com.example.urbaneye.data.repository.ComplaintRepository
import com.example.urbaneye.data.repository.SupportRepository
import kotlinx.coroutines.launch

class SupportViewModel : ViewModel() {

    private val supportRepository =
        SupportRepository(
            FirebaseSupportService()
        )

    private val complaintRepository =
        ComplaintRepository(
            FirebaseComplaintService()
        )

    var complaints by mutableStateOf<List<Complaint>>(emptyList())
        private set

    var supportCounts by mutableStateOf<Map<String, Int>>(emptyMap())
        private set

    var supportedMap by mutableStateOf<Map<String, Boolean>>(emptyMap())
        private set

    init {

        loadComplaints()

    }

    fun loadComplaints() {

        viewModelScope.launch {

            complaints = complaintRepository.getAllComplaints()

            complaints.forEach {

                refreshSupport(it.complaintId)

            }

        }

    }

    fun refreshSupport(
        complaintId: String
    ) {

        viewModelScope.launch {

            val count =
                supportRepository.getSupportCount(
                    complaintId
                )

            val liked =
                supportRepository.hasUserSupported(
                    complaintId
                )

            supportCounts =
                supportCounts.toMutableMap().apply {

                    put(
                        complaintId,
                        count
                    )

                }

            supportedMap =
                supportedMap.toMutableMap().apply {

                    put(
                        complaintId,
                        liked
                    )

                }

        }

    }

    fun toggleSupport(
        complaintId: String
    ) {

        viewModelScope.launch {

            val liked =
                supportedMap[complaintId] ?: false

            if (liked) {

                supportRepository.removeSupport(
                    complaintId
                )

            } else {

                supportRepository.supportComplaint(
                    complaintId
                )

            }

            refreshSupport(
                complaintId
            )

        }

    }

}