package com.example.urbaneye.data.remote

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

class FirebaseStorageService {

    private val storage = FirebaseStorage.getInstance()

    suspend fun uploadComplaintImage(

        imageUri: Uri

    ): Result<String> {

        return try {

            val fileName =

                "complaints/${System.currentTimeMillis()}.jpg"

            val ref = storage.reference.child(fileName)

            ref.putFile(imageUri).await()

            val downloadUrl =

                ref.downloadUrl.await().toString()

            Result.success(downloadUrl)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}