package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.usecases.RegisterUseCase

class RegisterViewModel : ViewModel() {

    var name by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var phone by mutableStateOf("")
        private set

    private val registerUseCase =
        RegisterUseCase()
    fun updateName(value: String) {
        name = value
    }

    fun updateEmail(value: String) {
        email = value
    }

    fun updatePhone(value: String) {
        phone = value
    }

    fun register(): Boolean {

        return registerUseCase.execute(
            name,
            email,
            phone
        )

    }

}

