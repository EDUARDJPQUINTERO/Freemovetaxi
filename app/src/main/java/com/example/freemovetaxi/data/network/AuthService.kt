package com.example.freemovetaxi.data.network

import android.util.Log
import com.example.freemovetaxi.data.models.RegisterData
import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.data.models.Trip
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

    fun register(data: RegisterData, onResult: (Result<Unit>) -> Unit) {
        auth.createUserWithEmailAndPassword(data.email, data.password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid
                if (uid == null) {
                    onResult(Result.failure(IllegalStateException("Usuario sin uid")))
                    return@addOnSuccessListener
                }

                val profile = mutableMapOf<String, Any>(
                    "name" to data.name,
                    "phone" to data.phone,
                    "email" to data.email,
                    "role" to if (data.isDriver) UserProfile.ROLE_DRIVER else UserProfile.ROLE_PASSENGER,
                    "createdAt" to FieldValue.serverTimestamp()
                )
                if (data.isDriver) {
                    profile["license"] = data.license
                    profile["plate"] = data.plate
                    profile["vehicle"] = data.vehicle
                }

                val batch = db.batch()
                batch.set(db.collection("users").document(uid), profile)
                if (data.isDriver) {
                    batch.set(
                        db.collection("drivers").document(uid),
                        mapOf(
                            "name" to data.name,
                            "vehicle" to data.vehicle,
                            "plate" to data.plate,
                            "available" to true,
                            "rating" to 5.0
                        )
                    )
                }
                batch.commit()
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
                            uid = user.uid,
                            name = doc.getString("name").orEmpty(),
                            email = doc.getString("email") ?: user.email.orEmpty(),
                            phone = doc.getString("phone").orEmpty(),
                            role = doc.getString("role") ?: UserProfile.ROLE_PASSENGER,
                            license = doc.getString("license").orEmpty(),
                            plate = doc.getString("plate").orEmpty(),
                            vehicle = doc.getString("vehicle").orEmpty()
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