package com.example.urbaneye.utils

import android.util.Patterns

object Validation {

    fun validateName(name: String): String? {

        return when {

            name.isBlank() ->
                "Name cannot be empty"

            name.length < 3 ->
                "Minimum 3 characters required"

            else -> null
        }

    }

    fun validateEmail(email: String): String? {

        return when {

            email.isBlank() ->
                "Email cannot be empty"

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Invalid Email"

            else -> null
        }

    }

    fun validatePassword(password: String): String? {

        return when {

            password.isBlank() ->
                "Password cannot be empty"

            password.length < 8 ->
                "Minimum 8 characters"

            !password.any { it.isUpperCase() } ->
                "Add one uppercase letter"

            !password.any { it.isLowerCase() } ->
                "Add one lowercase letter"

            !password.any { it.isDigit() } ->
                "Add one digit"

            else -> null
        }

    }

}