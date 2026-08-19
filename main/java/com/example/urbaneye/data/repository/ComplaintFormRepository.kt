package com.example.urbaneye.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ComplaintFormRepository {

    private val auth = FirebaseAuth.getInstance()

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getCitizenName(): String {

        val uid = auth.currentUser?.uid ?: return ""

        val snapshot = firestore
            .collection("users")
            .document(uid)
            .get()
            .await()

        return snapshot.getString("fullName") ?: ""

    }

    fun getCurrentDate(): String {

        return SimpleDateFormat(

            "dd MMMM yyyy",

            Locale.getDefault()

        ).format(Date())

    }

}