package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.models.UserModel
import com.example.freemovetaxi.data.network.FirestoreService

class UserRepository(

    private val firestoreService:
    FirestoreService =
        FirestoreService()

) {

    fun saveUser(
        user: UserModel
    ) {

        firestoreService.saveUser(
            user
        )

    }

}