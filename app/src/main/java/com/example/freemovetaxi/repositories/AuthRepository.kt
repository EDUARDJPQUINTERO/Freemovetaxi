package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.network.AuthService

class AuthRepository(

    private val authService:
    AuthService =
        AuthService()

) {

    fun login(
        email: String,
        password: String
    ): Boolean {

        return authService.login(
            email,
            password
        )

    }

    fun logout() {

        authService.logout()

    }

    fun hasSession(): Boolean {

        return authService
            .currentUser() != null

    }

}