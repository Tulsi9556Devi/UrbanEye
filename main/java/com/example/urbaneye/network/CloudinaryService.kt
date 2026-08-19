package com.example.urbaneye.network

import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONObject
import java.io.File
import android.util.Log

class CloudinaryService {

    companion object {

        private const val CLOUD_NAME = "bl8jpo9p"

        private const val UPLOAD_PRESET = "urbaneye_upload"

    }

    private val client = OkHttpClient()

    suspend fun uploadImage(
        imageUri: Uri
    ): Result<String> = withContext(Dispatchers.IO) {

        try {

            val file = File(
                requireNotNull(imageUri.path)
            )

            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    file.name,
                    file.asRequestBody("image/*".toMediaType())
                )
                .addFormDataPart(
                    "upload_preset",
                    UPLOAD_PRESET
                )
                .build()

            val request = Request.Builder()
                .url("https://api.cloudinary.com/v1_1/$CLOUD_NAME/image/upload")
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()

            val responseBody = response.body?.string()

            if (!response.isSuccessful || responseBody == null) {

                android.util.Log.e(
                    "Cloudinary",
                    "HTTP ${response.code} : $responseBody"
                )

                return@withContext Result.failure(
                    Exception("HTTP ${response.code} : $responseBody")
                )

            }

            val imageUrl = JSONObject(responseBody)
                .getString("secure_url")

            Result.success(imageUrl)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}