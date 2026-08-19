package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreDashboardService {

    private val firestore = FirebaseFirestore.getInstance()

    private val auth = FirebaseAuth.getInstance()

    suspend fun getCurrentUser(): User? {

        val uid = auth.currentUser?.uid ?: return null

        val snapshot = firestore
            .collection("users")
            .document(uid)
            .get()
            .await()

        return snapshot.toObject(User::class.java)

    }

}