package com.example.freemovetaxi.data.network

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import android.util.Log
class AuthService {

    private val auth =
        FirebaseAuth.getInstance()

    fun login(
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        auth.signInWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener {
            onResult(
                it.isSuccessful
            )
        }
    }

    fun register(
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener {
            onResult(
                it.isSuccessful
            )
        }
    }

    fun currentUser(): FirebaseUser? {
        return auth.currentUser
    }

    fun logout() {
        auth.signOut()
    }
}
