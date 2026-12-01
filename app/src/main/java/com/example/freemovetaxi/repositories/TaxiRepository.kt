package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.network.AuthService
import com.example.freemovetaxi.data.network.FirestoreService

class TaxiRepository(

    private val authService: AuthService =
        AuthService(),

    private val firestoreService: FirestoreService =
        FirestoreService()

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

    fun register(
        name: String,
        email: String,
        phone: String
    ): Boolean {

        return name.isNotBlank()
                && email.isNotBlank()
                && phone.isNotBlank()

    }

}