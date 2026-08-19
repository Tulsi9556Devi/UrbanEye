package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.FirebaseComplaintService
import android.net.Uri
import com.example.urbaneye.data.remote.StorageService
class ComplaintRepository(

    private val service: FirebaseComplaintService

) {

    suspend fun submitComplaint(

        complaint: Complaint

    ): Result<Unit> {

        return try {

            service.submitComplaint(complaint)

            Result.success(Unit)

        }

        catch (e: Exception) {

            Result.failure(e)

        }

    }

    fun getCurrentUserId(): String {

        return service.currentUserId()

    }
    private val storageService = StorageService()
    suspend fun uploadImage(

        uri: Uri

    ): Result<String> {

        return try {

            Result.success(

                storageService.uploadComplaintImage(uri)

            )

        }

        catch (e: Exception) {

            Result.failure(e)

        }

    }
    suspend fun getAllComplaints(): List<Complaint> {

        return service.getAllComplaints()

    }
}