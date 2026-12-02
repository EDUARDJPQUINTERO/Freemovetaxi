package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class RegisterUseCase(

    private val repository:
    AuthRepository =
        AuthRepository()

) {

    fun execute(

        email: String,

        password: String,

        onResult: (Boolean) -> Unit

    ) {

        repository.register(

            email,

            password,

            onResult

        )

    }

}