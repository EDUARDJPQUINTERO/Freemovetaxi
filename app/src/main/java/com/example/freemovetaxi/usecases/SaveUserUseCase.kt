package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.UserModel
import com.example.freemovetaxi.repositories.UserRepository

class SaveUserUseCase(

    private val repository:
    UserRepository =
        UserRepository()

) {

    fun execute(
        user: UserModel
    ) {

        repository.saveUser(
            user
        )

    }

}