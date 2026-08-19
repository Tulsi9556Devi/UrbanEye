package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.Admin
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AdminFirestoreService {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getCurrentAdmin(): Admin? {

        val uid =
            FirebaseAuth.getInstance()
                .currentUser?.uid
                ?: return null

        val snapshot =
            firestore
                .collection("users")
                .document(uid)
                .get()
                .await()

        return snapshot.toObject(Admin::class.java)
    }

    suspend fun isCurrentUserAdmin(): Boolean {

        val uid =
            FirebaseAuth.getInstance()
                .currentUser?.uid
                ?: return false

        return firestore
            .collection("users")
            .document(uid)
            .get()
            .await()
            .exists()
    }
}