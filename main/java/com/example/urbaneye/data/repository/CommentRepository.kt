package com.example.urbaneye.data.repository

import com.example.urbaneye.data.model.Comment
import com.example.urbaneye.data.remote.FirebaseCommentService

class CommentRepository(

    private val service: FirebaseCommentService

) {

    suspend fun addComment(

        comment: Comment

    ): Result<Unit> {

        return try {

            service.addComment(comment)

            Result.success(Unit)

        }

        catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun getComments(

        complaintId: String

    ): List<Comment> {

        return service.getComments(

            complaintId

        )

    }

}