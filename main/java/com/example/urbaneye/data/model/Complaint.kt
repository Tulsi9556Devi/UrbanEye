package com.example.urbaneye.data.model

data class Complaint(

    val complaintId: String = "",

    val userId: String = "",

    val userName: String = "",

    val title: String = "",

    val description: String = "",

    val category: String = "",

    val imageUrl: String = "",

    val latitude: Double = 0.0,

    val longitude: Double = 0.0,

    val address: String = "",

    val status: String = "Pending",

    val createdAt: Long = System.currentTimeMillis(),

    val assignedAt: Long? = null,

    val inProgressAt: Long? = null,

    val resolvedAt: Long? = null,

    val supportCount: Int = 0,

    val commentsCount: Int = 0,

    val department: String = "",

    val assignedAdmin: String = "",

    val completionImageUrl: String = ""

)