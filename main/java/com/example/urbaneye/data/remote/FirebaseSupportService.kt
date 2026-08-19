package com.example.urbaneye.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseSupportService {

    private val firestore = FirebaseFirestore.getInstance()

    private val auth = FirebaseAuth.getInstance()

    suspend fun supportComplaint(

        complaintId: String

    ) {

        val userId = auth.currentUser?.uid ?: return

        val support = hashMapOf(

            "complaintId" to complaintId,

            "userId" to userId,

            "supportedAt" to System.currentTimeMillis()

        )

        firestore

            .collection("support")

            .document("${complaintId}_$userId")

            .set(support)

            .await()

    }

    suspend fun removeSupport(

        complaintId: String

    ) {

        val userId = auth.currentUser?.uid ?: return

        firestore

            .collection("support")

            .document("${complaintId}_$userId")

            .delete()

            .await()

    }

    suspend fun hasUserSupported(

        complaintId: String

    ): Boolean {

        val userId = auth.currentUser?.uid ?: return false

        return firestore

            .collection("support")

            .document("${complaintId}_$userId")

            .get()

            .await()

            .exists()

    }

    suspend fun getSupportCount(

        complaintId: String

    ): Int {

        return firestore

            .collection("support")

            .whereEqualTo(

                "complaintId",

                complaintId

            )

            .get()

            .await()

            .size()

    }

}