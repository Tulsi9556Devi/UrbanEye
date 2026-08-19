package com.example.urbaneye.data.model

data class User(

    val uid: String = "",

    val fullName: String = "",

    val email: String = "",

    val role: String = "user",

    val complaintCount: Int = 0,

    val profileImage: String = "",

    val createdAt: Long = System.currentTimeMillis()

)