package com.example.freemovetaxi.data.network

import android.util.Log
import com.example.freemovetaxi.data.models.DriverInfo
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.models.TripMessage
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

class TripService(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val tag = "TripService"

    val uid: String get() = auth.currentUser?.uid.orEmpty()

    fun findAvailableDriver(onResult: (Result<DriverInfo?>) -> Unit) {
        db.collection("drivers")
            .whereEqualTo("available", true)
            .limit(1)
            .get()
            .addOnSuccessListener { snap ->
                val d = snap.documents.firstOrNull()
                onResult(
                    Result.success(
                        d?.let {
                            DriverInfo(
                                uid = it.id,
                                name = it.getString("name").orEmpty(),
                                vehicle = it.getString("vehicle").orEmpty(),
                                plate = it.getString("plate").orEmpty(),
                                rating = it.getDouble("rating") ?: 5.0
                            )
                        }
                    )
                )
            }
            .addOnFailureListener {
                Log.e(tag, "findAvailableDriver falló", it)
                onResult(Result.failure(it))
            }
    }

    fun requestTrip(
        passengerName: String,
        driverUid: String,
        driverName: String,
        route: String,
        fare: Long,
        onResult: (Result<String>) -> Unit
    ) {
        val ref = db.collection("trips").document()
        val data = hashMapOf<String, Any>(
            "passengerUid" to uid,
            "passengerName" to passengerName,
            "driverUid" to driverUid,
            "driverName" to driverName,
            "participants" to listOf(uid, driverUid),
            "route" to route,
            "estimatedFare" to fare,
            "status" to Trip.STATUS_REQUESTED,
            "createdAt" to FieldValue.serverTimestamp()
        )
        ref.set(data)
            .addOnSuccessListener {
                onResult(Result.success(ref.id))
            }
            .addOnFailureListener {
                Log.e(tag, "requestTrip falló", it)
                onResult(Result.failure(it))
            }
    }

    fun observeMyTrips(onChange: (List<Trip>) -> Unit): ListenerRegistration =
        db.collection("trips")
            .whereArrayContains("participants", uid)
            .addSnapshotListener { snap, e ->
                if (e != null) {
                    Log.e(tag, "observeMyTrips falló", e)
                    return@addSnapshotListener
                }
                onChange(
                    snap?.documents.orEmpty()
                        .map { it.toTrip() }
                        .sortedByDescending { it.createdAt }
                )
            }

    fun observeTrip(tripId: String, onChange: (Trip?) -> Unit): ListenerRegistration =
        db.collection("trips").document(tripId)
            .addSnapshotListener { doc, e ->
                if (e != null) {
                    Log.e(tag, "observeTrip falló", e)
                    return@addSnapshotListener
                }
                onChange(doc?.takeIf { it.exists() }?.toTrip())
            }

    fun updateStatus(tripId: String, status: String) {
        db.collection("trips").document(tripId)
            .update("status", status)
            .addOnSuccessListener {
                db.collection("trips").document(tripId).get().addOnSuccessListener { doc ->
                    val driverUid = doc.getString("driverUid")
                    if (!driverUid.isNullOrEmpty()) {
                        val isAvailable = status == Trip.STATUS_COMPLETED || status == Trip.STATUS_CANCELLED
                        db.collection("drivers").document(driverUid).update("available", isAvailable)
                    }
                }
            }
            .addOnFailureListener { Log.e(tag, "updateStatus falló", it) }
    }

    fun observeMessages(tripId: String, onChange: (List<TripMessage>) -> Unit): ListenerRegistration =
        db.collection("trips").document(tripId).collection("messages")
            .addSnapshotListener { snap, e ->
                if (e != null) {
                    Log.e(tag, "observeMessages falló", e)
                    return@addSnapshotListener
                }
                val list = snap?.documents.orEmpty().map {
                    TripMessage(
                        id = it.id,
                        senderId = it.getString("senderId").orEmpty(),
                        text = it.getString("text").orEmpty(),
                        createdAt = it.getTimestamp(
                            "createdAt",
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )?.toDate()?.time ?: 0L
                    )
                }.sortedBy { it.createdAt }
                onChange(list)
            }

    fun sendMessage(tripId: String, text: String, onResult: (Result<Unit>) -> Unit) {
        val message = hashMapOf<String, Any>(
            "senderId" to uid,
            "text" to text,
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("trips").document(tripId).collection("messages")
            .add(message)
            .addOnSuccessListener { onResult(Result.success(Unit)) }
            .addOnFailureListener {
                Log.e(tag, "sendMessage falló", it)
                onResult(Result.failure(it))
            }
    }

    private fun DocumentSnapshot.toTrip() = Trip(
        id = id,
        passengerUid = getString("passengerUid").orEmpty(),
        passengerName = getString("passengerName").orEmpty(),
        driverUid = getString("driverUid").orEmpty(),
        driverName = getString("driverName").orEmpty(),
        route = getString("route").orEmpty(),
        estimatedFare = getLong("estimatedFare") ?: 0L,
        status = getString("status") ?: Trip.STATUS_REQUESTED,
        createdAt = getTimestamp(
            "createdAt",
            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
        )?.toDate()?.time ?: 0L
    )
}
