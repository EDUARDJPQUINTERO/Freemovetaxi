package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.TaxiRepository

class RegisterUseCase(

    private val repository: TaxiRepository =
        TaxiRepository()

) {

    fun execute(
        name: String,
        email: String,
        phone: String
    ): Boolean {

        return repository.register(
            name,
            email,
            phone
        )

    }

}