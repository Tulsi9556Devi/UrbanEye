package com.example.urbaneye.data.remote

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class FirebaseAuthService {

    private val firebaseAuth = FirebaseAuth.getInstance()


    suspend fun registerUser(
        email: String,
        password: String
    ) {

        firebaseAuth
            .createUserWithEmailAndPassword(
                email,
                password
            )
            .await()
    }


    suspend fun loginUser(
        email: String,
        password: String
    ) {

        firebaseAuth
            .signInWithEmailAndPassword(
                email,
                password
            )
            .await()
    }


    fun logout() {

        firebaseAuth.signOut()

    }


    fun getCurrentUser() =
        firebaseAuth.currentUser

}