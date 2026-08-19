package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.User
import com.example.urbaneye.data.remote.FirestoreDashboardService

class DashboardRepository {

    private val service = FirestoreDashboardService()

    suspend fun getCurrentUser(): User? {

        return service.getCurrentUser()

    }

}