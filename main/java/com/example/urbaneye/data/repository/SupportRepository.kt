package com.example.urbaneye.data.repository

import com.example.urbaneye.data.remote.FirebaseSupportService

class SupportRepository(

    private val service: FirebaseSupportService

) {

    suspend fun supportComplaint(

        complaintId: String

    ) {

        service.supportComplaint(

            complaintId

        )

    }

    suspend fun removeSupport(

        complaintId: String

    ) {

        service.removeSupport(

            complaintId

        )

    }

    suspend fun hasUserSupported(

        complaintId: String

    ): Boolean {

        return service.hasUserSupported(

            complaintId

        )

    }

    suspend fun getSupportCount(

        complaintId: String

    ): Int {

        return service.getSupportCount(

            complaintId

        )

    }

}