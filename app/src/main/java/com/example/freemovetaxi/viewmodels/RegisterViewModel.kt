package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

import android.util.Patterns
import com.example.freemovetaxi.usecases.RegisterUseCase
import com.example.freemovetaxi.viewmodels.states.AuthUiState

class RegisterViewModel : ViewModel() {

    var name by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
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

    fun updatePassword(
        value: String
    ) {
        password = value
    }

    fun updatePhone(
        value: String
    ) {
        phone = value
    }

    fun register() {

        if (
            email.isBlank()
        ) {

            authState =
                authState.copy(
                    error =
                        "Debe ingresar un correo"
                )

            return

        }

        if (
            password.length < 6
        ) {

            authState =
                authState.copy(
                    error =
                        "La contraseña debe tener al menos 6 caracteres"
                )

            return

        }

        registerUseCase.execute(

            email,

            password

        ) {

            authState =
                authState.copy(

                    isAuthenticated = it,

                    error =
                        if (it)
                            null
                        else
                            "No fue posible registrar la cuenta"

                )

        }

    }
}
