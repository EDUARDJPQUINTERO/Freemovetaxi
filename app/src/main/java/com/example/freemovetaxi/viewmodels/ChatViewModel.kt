package com.example.freemovetaxi.viewmodels

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import com.example.freemovetaxi.data.models.TripMessage
import com.example.freemovetaxi.data.network.TripService
import com.example.freemovetaxi.utils.NotificationManagerHelper
import com.google.firebase.firestore.ListenerRegistration

class ChatViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val tripId: String = savedStateHandle.get<String>("tripId").orEmpty()
    private val service = TripService()
    private val notificationHelper = NotificationManagerHelper(application.applicationContext)
    private val listeners = mutableListOf<ListenerRegistration>()

    val myUid: String = service.uid

    private val previousMessageIds = mutableSetOf<String>()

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
        notificationHelper.createChannel()

        listeners += service.observeTrip(tripId) { trip ->
            if (trip != null) {
                canSend = trip.isActive
                title = if (myUid == trip.passengerUid) trip.driverName else trip.passengerName
            }
        }

        listeners += service.observeMessages(tripId) { newMessages ->
            if (previousMessageIds.isNotEmpty()) {
                val incomingMessage = newMessages.lastOrNull {
                    !previousMessageIds.contains(it.id) && it.senderId != myUid
                }
                if (incomingMessage != null) {
                    notificationHelper.sendNotification(
                        title = "Nuevo mensaje de ${title.ifBlank { "viaje" }}",
                        message = incomingMessage.text
                    )
                }
            }
            previousMessageIds.clear()
            previousMessageIds.addAll(newMessages.map { it.id })

            messages = newMessages
        }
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
