package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.usecases.LoginUseCase

class LoginViewModel : ViewModel() {

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    fun updateEmail(value: String) {
        email = value
    }

    fun updatePassword(value: String) {
        password = value
    }
    private val loginUseCase =
        LoginUseCase()
    var loginState by mutableStateOf(
        false
    )
        private set
    fun login() {

        loginState =
            loginUseCase.execute(
                email,
                password
            )

    }
}