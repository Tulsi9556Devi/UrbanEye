package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Complaint
import com.example.urbaneye.data.remote.FirebaseMapService

class MapRepository(

    private val service: FirebaseMapService

) {

    suspend fun getComplaints(): Result<List<Complaint>> {

        return try {

            Result.success(

                service.getComplaints()

            )

        }

        catch (e: Exception) {

            Result.failure(e)

        }

    }

}