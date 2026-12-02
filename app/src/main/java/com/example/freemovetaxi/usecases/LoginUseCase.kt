package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class LoginUseCase(

    private val repository:
    AuthRepository =
        AuthRepository()

) {

    fun execute(

        email: String,

        password: String,

        onResult: (Boolean) -> Unit

    ) {

        repository.login(

            email,
            password,

            onResult

        )

    }

}