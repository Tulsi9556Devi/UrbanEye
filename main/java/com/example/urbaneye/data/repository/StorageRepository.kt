package com.example.urbaneye.data.repository

import android.net.Uri
import com.example.urbaneye.data.remote.FirebaseStorageService

class StorageRepository(

    private val storageService: FirebaseStorageService

) {

    suspend fun uploadImage(

        imageUri: Uri

    ): Result<String> {

        return storageService.uploadComplaintImage(

            imageUri

        )

    }

}