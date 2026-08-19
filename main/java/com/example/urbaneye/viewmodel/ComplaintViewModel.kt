package com.example.urbaneye.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.FirebaseComplaintService
import com.example.urbaneye.data.repository.ComplaintRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import com.example.urbaneye.data.remote.FirestoreService
import java.util.UUID

class ComplaintViewModel : ViewModel() {

    private val repository = ComplaintRepository(
        FirebaseComplaintService()
    )
    private val firestoreService = FirestoreService()
    var isLoading by mutableStateOf(false)
        private set

    var submitSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun submitComplaint(
        title: String,
        description: String,
        category: String,
        imageUri: Uri,
        latitude: Double,
        longitude: Double,
        address: String
    ) {

        isLoading = true
        errorMessage = null

        viewModelScope.launch {

            val uploadResult = repository.uploadImage(imageUri)

            uploadResult.onSuccess { imageUrl ->

                val currentUser = firestoreService.getCurrentUser()

                val name = currentUser?.fullName ?: "Citizen"
                android.util.Log.d("UrbanEye", "USERNAME = $name")
                android.util.Log.d("UrbanEye", "Firestore Name = $name")

                val complaint = Complaint(

                    complaintId = UUID.randomUUID().toString(),

                    userId = repository.getCurrentUserId(),

                    userName = name,

                    title = title,

                    description = description,

                    category = category,

                    imageUrl = imageUrl,

                    latitude = latitude,

                    longitude = longitude,

                    address = address

                )

                val result = repository.submitComplaint(complaint)

                isLoading = false

                result.onSuccess {
                    submitSuccess = true
                }

                result.onFailure {
                    errorMessage = it.localizedMessage
                }
            }

            uploadResult.onFailure {

                isLoading = false

                errorMessage = it.localizedMessage
            }
        }
    }

    fun resetState() {

        submitSuccess = false

        errorMessage = null
    }

    suspend fun uploadImage(
        imageUri: Uri
    ): String? {

        val result = repository.uploadImage(imageUri)

        return result.getOrNull()
    }
}