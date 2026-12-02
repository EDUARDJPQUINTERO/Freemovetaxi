package com.example.freemovetaxi.repositories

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

        onResult: (Boolean) -> Unit

    ) {

        authService.register(

            email,

            password,

            onResult

        )

    }

    fun hasSession() =

        authService.currentUser() != null

    fun logout() {

        authService.logout()

    }

}