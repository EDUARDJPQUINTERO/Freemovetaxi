package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class LoginUseCase(

    private val repository:
    AuthRepository =
        AuthRepository()

) {

    fun execute(
        email: String,
        password: String
    ): Boolean {

        return repository.login(
            email,
            password
        )

    }

}