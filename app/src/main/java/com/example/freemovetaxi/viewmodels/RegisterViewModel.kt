package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

import android.util.Patterns
import com.example.freemovetaxi.usecases.RegisterUseCase
import com.example.freemovetaxi.viewmodels.states.AuthUiState
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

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
        if (authState.isLoading) return

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            authState = authState.copy(error = "Correo no válido")
            return
        }
        if (password.length < 6) {
            authState = authState.copy(error = "La contraseña debe tener al menos 6 caracteres")
            return
        }

        authState = authState.copy(isLoading = true, error = null)

        registerUseCase.execute(email, password, name.trim(), phone.trim()) { result ->
            authState = result.fold(
                onSuccess = { authState.copy(isLoading = false, isAuthenticated = true, error = null) },
                onFailure = { authState.copy(isLoading = false, error = errorMessage(it)) }
            )
        }
    }

    private fun errorMessage(e: Throwable) = when (e) {
        is FirebaseAuthWeakPasswordException -> "La contraseña es muy débil"
        is FirebaseAuthUserCollisionException -> "Ese correo ya está registrado"
        is FirebaseAuthInvalidCredentialsException -> "Correo no válido"
        is FirebaseNetworkException -> "Sin conexión a internet"
        else -> "No fue posible registrar la cuenta"
    }
}
