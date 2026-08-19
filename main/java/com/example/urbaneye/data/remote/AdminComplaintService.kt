package com.example.urbaneye.data.remote

import android.net.Uri
import com.example.urbaneye.data.model.Complaint
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AdminComplaintService {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getAllComplaints(): List<Complaint> {

        return firestore
            .collection("complaints")
            .get()
            .await()
            .toObjects(Complaint::class.java)

    }

    suspend fun getComplaint(

        complaintId: String

    ): Complaint? {

        return firestore
            .collection("complaints")
            .document(complaintId)
            .get()
            .await()
            .toObject(Complaint::class.java)

    }

    suspend fun updateDepartment(

        complaintId: String,

        department: String

    ) {

        firestore
            .collection("complaints")
            .document(complaintId)
            .update(

                "department",
                department

            )
            .await()

    }

    suspend fun updateAssignedAdmin(

        complaintId: String,

        adminName: String

    ) {

        firestore
            .collection("complaints")
            .document(complaintId)
            .update(

                "assignedAdmin",
                adminName,

                "assignedAt",
                System.currentTimeMillis()

            )
            .await()

    }

    suspend fun updateStatus(

        complaintId: String,

        status: String

    ) {

        val updates = hashMapOf<String, Any>(

            "status" to status

        )

        when (status) {

            "Assigned" ->

                updates["assignedAt"] =
                    System.currentTimeMillis()

            "In Progress" ->

                updates["inProgressAt"] =
                    System.currentTimeMillis()

            "Resolved" ->

                updates["resolvedAt"] =
                    System.currentTimeMillis()

        }

        firestore
            .collection("complaints")
            .document(complaintId)
            .update(updates)
            .await()

    }

    suspend fun updateCompletionImage(

        complaintId: String,

        imageUrl: String

    ) {

        firestore
            .collection("complaints")
            .document(complaintId)
            .update(

                "completionImageUrl",
                imageUrl

            )
            .await()

    }

    suspend fun deleteComplaint(

        complaintId: String

    ) {

        firestore
            .collection("complaints")
            .document(complaintId)
            .delete()
            .await()

    }

}