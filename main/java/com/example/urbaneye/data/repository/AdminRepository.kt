package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Admin
import com.example.urbaneye.data.remote.AdminFirestoreService

class AdminRepository(

    private val service: AdminFirestoreService

) {

    suspend fun getCurrentAdmin(): Admin? {

        return service.getCurrentAdmin()

    }

    suspend fun isCurrentUserAdmin(): Boolean {

        return service.isCurrentUserAdmin()

    }

}