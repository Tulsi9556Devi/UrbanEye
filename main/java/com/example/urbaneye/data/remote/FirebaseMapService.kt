package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.Complaint
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseMapService {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getComplaints(): List<Complaint> {

        return firestore

            .collection("complaints")

            .get()

            .await()

            .toObjects(Complaint::class.java)

    }

}