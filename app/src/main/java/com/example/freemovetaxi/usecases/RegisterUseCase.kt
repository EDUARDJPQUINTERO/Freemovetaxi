package com.example.freemovetaxi.usecases

class RegisterUseCase {

    fun execute(
        name: String,
        email: String,
        phone: String
    ): Boolean {

        return name.isNotBlank()
                && email.isNotBlank()
                && phone.isNotBlank()

    }

}