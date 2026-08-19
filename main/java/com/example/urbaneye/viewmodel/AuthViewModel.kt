package com.example.urbaneye.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.urbaneye.data.remote.FirebaseAuthService
import com.example.urbaneye.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository(FirebaseAuthService())

    var isLoading by mutableStateOf(false)
        private set

    var authSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun signup(
        fullName: String,
        email: String,
        password: String
    ) {

        isLoading = true
        errorMessage = null

        viewModelScope.launch {

            val result = repository.signup(
                fullName,
                email,
                password
            )

            isLoading = false

            result.onSuccess {

                authSuccess = true

            }

            result.onFailure {

                errorMessage =
                    it.message ?: "Signup Failed"

            }

        }

    }

    fun login(
        email: String,
        password: String
    ) {

        isLoading = true
        errorMessage = null

        viewModelScope.launch {

            val result = repository.login(email, password)

            isLoading = false

            result.onSuccess {

                authSuccess = true

            }

            result.onFailure {

                errorMessage =
                    it.message ?: "Login Failed"

            }

        }

    }

    fun clearState() {

        authSuccess = false
        errorMessage = null

    }
}