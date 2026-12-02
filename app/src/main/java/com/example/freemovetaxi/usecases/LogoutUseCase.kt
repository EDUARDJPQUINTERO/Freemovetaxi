package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.AuthRepository

class LogoutUseCase(
    private val repository: AuthRepository = AuthRepository()
) {
    fun execute() = repository.logout()
}