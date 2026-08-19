package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.Complaint
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseComplaintService {

    private val firestore = FirebaseFirestore.getInstance()

    private val auth = FirebaseAuth.getInstance()

    suspend fun submitComplaint(

        complaint: Complaint

    ) {

        firestore
            .collection("complaints")
            .document(complaint.complaintId)
            .set(complaint)
            .await()

    }

    fun currentUserId(): String {

        return auth.currentUser?.uid ?: ""

    }
    suspend fun getAllComplaints(): List<Complaint> {

        return firestore

            .collection("complaints")

            .get()

            .await()

            .toObjects(Complaint::class.java)

    }

}