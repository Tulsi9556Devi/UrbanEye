package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Complaint
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class TrackingRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getMyComplaints(): Result<List<Complaint>> {

        return try {

            val uid = FirebaseAuth
                .getInstance()
                .currentUser!!
                .uid

            val snapshot = firestore

                .collection("complaints")

                .whereEqualTo("userId", uid)

                .get()

                .await()

            val complaints = snapshot.documents.mapNotNull {

                it.toObject(Complaint::class.java)

            }

            Result.success(complaints)

        }

        catch (e: Exception) {

            Result.failure(e)

        }

    }

}