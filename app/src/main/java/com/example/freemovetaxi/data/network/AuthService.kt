package com.example.freemovetaxi.data.network

import android.util.Log
import com.example.freemovetaxi.data.models.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class AuthService(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {

    fun login(
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (!it.isSuccessful) {
                    Log.e("AuthService", "Login falló", it.exception)
                }
                onResult(it.isSuccessful)
            }
    }

    fun register(
        email: String,
        password: String,
        name: String,
        phone: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid
                if (uid == null) {
                    onResult(Result.failure(IllegalStateException("Usuario sin uid")))
                    return@addOnSuccessListener
                }
                val profile = mapOf(
                    "name" to name,
                    "phone" to phone,
                    "email" to email,
                    "createdAt" to FieldValue.serverTimestamp()
                )
                db.collection("users").document(uid).set(profile)
                    .addOnSuccessListener { onResult(Result.success(Unit)) }
                    .addOnFailureListener {
                        Log.e("AuthService", "Firestore falló", it)
                        onResult(Result.failure(it))
                    }
            }
            .addOnFailureListener {
                Log.e("AuthService", "Auth falló", it)
                onResult(Result.failure(it))
            }
    }
    fun getProfile(onResult: (Result<UserProfile>) -> Unit) {
        val user = auth.currentUser
        if (user == null) {
            onResult(Result.failure(IllegalStateException("Sin sesión")))
            return
        }
        db.collection("users").document(user.uid).get()
            .addOnSuccessListener { doc ->
                onResult(
                    Result.success(
                        UserProfile(
                            name = doc.getString("name").orEmpty(),
                            email = doc.getString("email") ?: user.email.orEmpty(),
                            phone = doc.getString("phone").orEmpty()
                        )
                    )
                )
            }
            .addOnFailureListener {
                Log.e("AuthService", "No se pudo leer el perfil", it)
                onResult(Result.failure(it))
            }
    }
    fun currentUser(): FirebaseUser? = auth.currentUser

    fun logout() {
        auth.signOut()
    }
}