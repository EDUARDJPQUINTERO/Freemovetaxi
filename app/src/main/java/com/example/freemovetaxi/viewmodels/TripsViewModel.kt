package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.network.TripService
import com.google.firebase.firestore.ListenerRegistration

class TripsViewModel : ViewModel() {

    private val service = TripService()
    private val listener: ListenerRegistration

    var trips by mutableStateOf<List<Trip>>(emptyList())
        private set

    val activeTrip: Trip? get() = trips.firstOrNull { it.isActive }

    init {
        listener = service.observeMyTrips { trips = it }
    }

    fun updateStatus(tripId: String, status: String) =
        service.updateStatus(tripId, status)

    override fun onCleared() {
        listener.remove()
    }
}