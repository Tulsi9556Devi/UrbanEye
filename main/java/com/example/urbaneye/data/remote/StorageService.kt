package com.example.urbaneye.data.remote

import android.net.Uri
import com.example.urbaneye.network.CloudinaryService

class StorageService {

    private val cloudinaryService = CloudinaryService()

    suspend fun uploadComplaintImage(

        imageUri: Uri

    ): String {

        val result = cloudinaryService.uploadImage(

            imageUri

        )

        return result.getOrThrow()

    }

}