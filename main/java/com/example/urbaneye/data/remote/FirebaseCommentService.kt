package com.example.urbaneye.data.remote

import com.example.urbaneye.data.model.Comment
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseCommentService {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun addComment(comment: Comment) {

        firestore
            .collection("comments")
            .document(comment.complaintId)
            .collection("items")
            .document(comment.commentId)
            .set(comment)
            .await()

    }

    suspend fun getComments(
        complaintId: String
    ): List<Comment> {

        return firestore
            .collection("comments")
            .document(complaintId)
            .collection("items")
            .orderBy("createdAt")
            .get()
            .await()
            .toObjects(Comment::class.java)

    }

}