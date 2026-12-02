package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class RegisterUseCase(
    private val repository: AuthRepository = AuthRepository()
) {
    fun execute(
        email: String,
        password: String,
        name: String,
        phone: String,
        onResult: (Result<Unit>) -> Unit
    ) = repository.register(email, password, name, phone, onResult)
}

