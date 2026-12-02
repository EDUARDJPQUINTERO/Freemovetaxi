package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.models.TripMessage
import com.example.freemovetaxi.data.network.TripService
import com.google.firebase.firestore.ListenerRegistration

class ChatViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    private val tripId: String = savedStateHandle.get<String>("tripId").orEmpty()
    private val service = TripService()
    private val listeners = mutableListOf<ListenerRegistration>()

    val myUid: String = service.uid

    var messages by mutableStateOf<List<TripMessage>>(emptyList())
        private set

    var currentMessage by mutableStateOf("")
        private set

    var canSend by mutableStateOf(false)
        private set

    var title by mutableStateOf("")
        private set

    var error by mutableStateOf<String?>(null)
        private set

    init {
        listeners += service.observeTrip(tripId) { trip ->
            if (trip != null) {
                canSend = trip.isActive
                title = if (myUid == trip.passengerUid) trip.driverName else trip.passengerName
            }
        }
        listeners += service.observeMessages(tripId) { messages = it }
    }

    fun updateMessage(value: String) {
        currentMessage = value
    }

    fun sendMessage() {
        val text = currentMessage.trim()
        if (text.isEmpty() || !canSend) return
        currentMessage = ""
        service.sendMessage(tripId, text) { result ->
            result.onFailure { error = "No se pudo enviar el mensaje" }
        }
    }

    override fun onCleared() {
        listeners.forEach { it.remove() }
    }
}