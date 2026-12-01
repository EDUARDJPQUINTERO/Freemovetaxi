package com.example.freemovetaxi.data.network

import com.example.freemovetaxi.data.models.UserModel
import com.google.firebase.firestore.FirebaseFirestore

class FirestoreService {

    private val firestore =
        FirebaseFirestore.getInstance()

    fun saveUser(
        user: UserModel
    ) {

        firestore
            .collection(
                FirebaseCollections.USERS
            )
            .document(
                user.uid
            )
            .set(user)

    }

    fun usersCollection() =
        firestore.collection(
            FirebaseCollections.USERS
        )

    fun driversCollection() =
        firestore.collection(
            FirebaseCollections.DRIVERS
        )

    fun tripsCollection() =
        firestore.collection(
            FirebaseCollections.TRIPS
        )

    fun messagesCollection() =
        firestore.collection(
            FirebaseCollections.MESSAGES
        )

}