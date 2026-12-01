package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

import com.example.freemovetaxi.usecases.RegisterUseCase
import com.example.freemovetaxi.viewmodels.states.AuthUiState

class RegisterViewModel : ViewModel() {

    var name by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var phone by mutableStateOf("")
        private set

    private val registerUseCase =
        RegisterUseCase()

    var authState by mutableStateOf(
        AuthUiState()
    )
        private set

    fun updateName(
        value: String
    ) {
        name = value
    }

    fun updateEmail(
        value: String
    ) {
        email = value
    }

    fun updatePhone(
        value: String
    ) {
        phone = value
    }

    fun register() {

        val success =
            registerUseCase.execute(
                name,
                email,
                phone
            )

        authState =
            authState.copy(
                isAuthenticated = success
            )

    }

}