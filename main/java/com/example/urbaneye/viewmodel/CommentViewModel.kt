package com.example.urbaneye.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.model.Comment
import com.example.urbaneye.data.remote.FirebaseCommentService
import com.example.urbaneye.data.remote.FirestoreService
import com.example.urbaneye.data.repository.CommentRepository
import kotlinx.coroutines.launch
import java.util.UUID

class CommentViewModel : ViewModel() {

    private val repository =
        CommentRepository(
            FirebaseCommentService()
        )

    private val firestoreService =
        FirestoreService()

    var comments by mutableStateOf<List<Comment>>(emptyList())
        private set

    var isSending by mutableStateOf(false)
        private set

    private var currentComplaintId = ""

    fun loadComments(
        complaintId: String
    ) {

        currentComplaintId = complaintId

        viewModelScope.launch {

            comments =
                repository.getComments(
                    complaintId
                )
        }
    }

    fun sendComment(
        complaintId: String,
        message: String
    ) {

        val text = message.trim()

        if (text.isBlank()) return

        if (isSending) return

        viewModelScope.launch {

            isSending = true

            try {

                val user =
                    firestoreService.getCurrentUser()

                val comment = Comment(

                    commentId = UUID.randomUUID().toString(),

                    complaintId = complaintId,

                    userId = user?.uid ?: "",

                    userName = user?.fullName ?: "Citizen",

                    message = text,

                    createdAt = System.currentTimeMillis()

                )

                repository.addComment(comment)

                comments =
                    repository.getComments(
                        complaintId
                    )

            }

            finally {

                isSending = false

            }

        }

    }

    fun refresh() {

        if (currentComplaintId.isNotBlank()) {

            loadComments(currentComplaintId)

        }

    }

}