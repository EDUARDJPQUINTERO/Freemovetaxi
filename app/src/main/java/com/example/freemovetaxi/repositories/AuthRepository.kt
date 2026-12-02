package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.data.network.AuthService

class AuthRepository(

    private val authService:
    AuthService =
        AuthService()

) {

    fun login(

        email: String,

        password: String,

        onResult: (Boolean) -> Unit

    ) {

        authService.login(

            email,
            password,

            onResult

        )

    }

    fun register(
        email: String,
        password: String,
        name: String,
        phone: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        authService.register(email, password, name, phone, onResult)
    }
    fun getProfile(onResult: (Result<UserProfile>) -> Unit) =
        authService.getProfile(onResult)
    fun hasSession() =

        authService.currentUser() != null

    fun logout() {

        authService.logout()

    }

}