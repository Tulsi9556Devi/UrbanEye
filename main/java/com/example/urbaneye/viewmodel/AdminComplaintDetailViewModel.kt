package com.example.urbaneye.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.AdminComplaintService
import com.example.urbaneye.data.remote.StorageService
import com.example.urbaneye.data.repository.AdminComplaintRepository
import kotlinx.coroutines.launch

class AdminComplaintDetailViewModel : ViewModel() {

    private val repository =

        AdminComplaintRepository(
            AdminComplaintService()
        )

    private val storageService =

        StorageService()

    var complaint by mutableStateOf<Complaint?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var success by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadComplaint(

        complaintId: String

    ) {

        viewModelScope.launch {

            isLoading = true

            complaint =
                repository.getComplaint(
                    complaintId
                )

            isLoading = false

        }

    }

    fun updateDepartment(

        department: String

    ) {

        complaint = complaint?.copy(

            department = department

        )

    }

    fun updateAssignedAdmin(

        admin: String

    ) {

        complaint = complaint?.copy(

            assignedAdmin = admin

        )

    }

    fun updateStatus(

        status: String

    ) {

        complaint = complaint?.copy(

            status = status

        )

    }

    fun uploadCompletionImage(

        imageUri: Uri

    ) {

        viewModelScope.launch {

            isLoading = true

            try {

                val imageUrl =

                    storageService.uploadComplaintImage(
                        imageUri
                    )

                complaint =
                    complaint?.copy(

                        completionImageUrl = imageUrl

                    )

            }

            catch (e: Exception) {

                errorMessage = e.localizedMessage

            }

            isLoading = false

        }

    }

    fun saveChanges() {

        val current = complaint ?: return

        viewModelScope.launch {

            isLoading = true

            try {

                repository.updateDepartment(

                    current.complaintId,

                    current.department

                )

                repository.updateAssignedAdmin(

                    current.complaintId,

                    current.assignedAdmin

                )

                repository.updateStatus(

                    current.complaintId,

                    current.status

                )

                repository.updateCompletionImage(

                    current.complaintId,

                    current.completionImageUrl

                )

                success = true

            }

            catch (e: Exception) {

                errorMessage = e.localizedMessage

            }

            isLoading = false

        }

    }

    fun deleteComplaint() {

        complaint?.let {

            viewModelScope.launch {

                repository.deleteComplaint(

                    it.complaintId

                )

                success = true

            }

        }

    }

    fun clearState() {

        success = false

        errorMessage = null

    }

}