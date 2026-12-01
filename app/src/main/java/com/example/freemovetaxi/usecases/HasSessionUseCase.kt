package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class HasSessionUseCase(

    private val repository:
    AuthRepository =
        AuthRepository()

) {

    fun execute(): Boolean {

        return repository.hasSession()

    }

}