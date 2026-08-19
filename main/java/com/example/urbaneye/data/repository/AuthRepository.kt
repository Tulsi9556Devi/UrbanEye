package com.example.urbaneye.data.repository

import com.example.urbaneye.data.remote.FirebaseAuthService
import com.example.urbaneye.data.remote.FirestoreService
import com.example.urbaneye.data.model.User
import com.google.firebase.auth.FirebaseAuth

private val firestoreService = FirestoreService()
private val firebaseAuth = FirebaseAuth.getInstance()
class AuthRepository(

    private val authService: FirebaseAuthService

) {

    suspend fun signup(
        fullName: String,
        email: String,
        password: String
    ): Result<Unit> {

        return try {

            authService.registerUser(
                email,
                password
            )
            val firebaseUser = firebaseAuth.currentUser!!

            val user = User(

                uid = firebaseUser.uid,

                fullName = fullName,

                email = email

            )

            firestoreService.saveUser(user)
            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Result<Unit> {

        return try {

            authService.loginUser(
                email,
                password
            )

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }
    }

    fun logout(){

        authService.logout()

    }

    fun getCurrentUser() =
        authService.getCurrentUser()

}