package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.RegisterData
import com.example.freemovetaxi.repositories.AuthRepository

class RegisterUseCase(
    private val repository: AuthRepository = AuthRepository()
) {
    fun execute(data: RegisterData, onResult: (Result<Unit>) -> Unit) =
        repository.register(data, onResult)
}

