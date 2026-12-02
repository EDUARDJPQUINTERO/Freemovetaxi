package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.repositories.AuthRepository

class GetProfileUseCase(
    private val repository: AuthRepository = AuthRepository()
) {
    fun execute(onResult: (Result<UserProfile>) -> Unit) =
        repository.getProfile(onResult)
}