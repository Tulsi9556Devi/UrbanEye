package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreService {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun saveUser(user: User) {

        firestore
            .collection("users")
            .document(user.uid)
            .set(user)
            .await()

    }

    suspend fun getCurrentUser(): User? {

        val uid = FirebaseAuth
            .getInstance()
            .currentUser
            ?.uid ?: return null

        val document = firestore
            .collection("users")
            .document(uid)
            .get()
            .await()

        return document.toObject(User::class.java)

    }
    suspend fun getUserRole(): String {

        val uid = FirebaseAuth
            .getInstance()
            .currentUser
            ?.uid
            ?: return ""

        val snapshot = firestore
            .collection("users")
            .document(uid)
            .get()
            .await()

        return snapshot.getString("role") ?: ""

    }

}