package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.AdminComplaintService

class AdminComplaintRepository(

    private val service: AdminComplaintService

) {

    suspend fun getAllComplaints(): List<Complaint> {

        return service.getAllComplaints()

    }

    suspend fun getComplaint(

        complaintId: String

    ): Complaint? {

        return service.getComplaint(

            complaintId

        )

    }

    suspend fun updateDepartment(

        complaintId: String,

        department: String

    ) {

        service.updateDepartment(

            complaintId,

            department

        )

    }

    suspend fun updateAssignedAdmin(

        complaintId: String,

        adminName: String

    ) {

        service.updateAssignedAdmin(

            complaintId,

            adminName

        )

    }

    suspend fun updateStatus(

        complaintId: String,

        status: String

    ) {

        service.updateStatus(

            complaintId,

            status

        )

    }

    suspend fun updateCompletionImage(

        complaintId: String,

        imageUrl: String

    ) {

        service.updateCompletionImage(

            complaintId,

            imageUrl

        )

    }

    suspend fun deleteComplaint(

        complaintId: String

    ) {

        service.deleteComplaint(

            complaintId

        )

    }

}