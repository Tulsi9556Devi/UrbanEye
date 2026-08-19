package com.example.urbaneye.data.model

data class Comment(

    val commentId: String = "",

    val complaintId: String = "",

    val userId: String = "",

    val userName: String = "",

    val message: String = "",

    val createdAt: Long = System.currentTimeMillis()

)