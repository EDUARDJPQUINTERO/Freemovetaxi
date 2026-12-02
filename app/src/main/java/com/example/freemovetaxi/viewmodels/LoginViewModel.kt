package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.usecases.LoginUseCase
import com.example.freemovetaxi.viewmodels.states.AuthUiState

class LoginViewModel : ViewModel() {

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    private val loginUseCase =
        LoginUseCase()

    var authState by mutableStateOf(
        AuthUiState()
    )
        private set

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

    fun login() {

        loginUseCase.execute(

            email,
            password

        ) {

            authState =

                authState.copy(

                    isAuthenticated =
                        it

                )

        }

    }

}
