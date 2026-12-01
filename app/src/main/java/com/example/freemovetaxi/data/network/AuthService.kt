package com.example.freemovetaxi.data.network

import com.google.firebase.auth.FirebaseAuth

class AuthService {

    private val auth =
        FirebaseAuth.getInstance()

    fun login(
        email: String,
        password: String
    ): Boolean {

        return email.isNotBlank() &&
                password.isNotBlank()

    }

    fun currentUser() =
        auth.currentUser

    fun logout() {

        auth.signOut()

    }

}