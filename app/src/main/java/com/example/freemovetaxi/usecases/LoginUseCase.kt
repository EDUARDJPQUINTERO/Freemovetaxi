package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.TaxiRepository

class LoginUseCase(

    private val repository: TaxiRepository =
        TaxiRepository()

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