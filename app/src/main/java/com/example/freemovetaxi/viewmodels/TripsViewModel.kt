package com.example.freemovetaxi.viewmodels

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.network.TripService
import com.example.freemovetaxi.utils.NotificationManagerHelper
import com.google.firebase.firestore.ListenerRegistration

class TripsViewModel(application: Application) : AndroidViewModel(application) {

    private val service = TripService()
    private val notificationHelper = NotificationManagerHelper(application.applicationContext)
    private val listener: ListenerRegistration

    private val previousStatusMap = mutableMapOf<String, String>()

    var trips by mutableStateOf<List<Trip>>(emptyList())
        private set

    val activeTrip: Trip? get() = trips.firstOrNull { it.isActive }

    init {
        notificationHelper.createChannel()
        listener = service.observeMyTrips { updatedTrips ->
            updatedTrips.forEach { trip ->
                val prevStatus = previousStatusMap[trip.id]
                if (prevStatus != null && prevStatus != trip.status) {
                    notifyStatusChange(trip)
                } else if (prevStatus == null && trip.status == Trip.STATUS_REQUESTED) {
                    if (service.uid == trip.driverUid) {
                        notificationHelper.sendNotification(
                            title = "¡Nueva solicitud de viaje!",
                            message = "${trip.passengerName} ha solicitado la ruta: ${trip.route}"
                        )
                    }
                }
                previousStatusMap[trip.id] = trip.status
            }
            trips = updatedTrips
        }
    }

    private fun notifyStatusChange(trip: Trip) {
        when (trip.status) {
            Trip.STATUS_ACCEPTED -> {
                if (service.uid == trip.passengerUid) {
                    notificationHelper.sendNotification(
                        title = "¡Viaje Aceptado!",
                        message = "El conductor ${trip.driverName} aceptó tu viaje."
                    )
                } else {
                    notificationHelper.sendNotification(
                        title = "¡Viaje Aceptado!",
                        message = "Has aceptado el viaje de ${trip.passengerName}."
                    )
                }
            }
            Trip.STATUS_IN_PROGRESS -> {
                notificationHelper.sendNotification(
                    title = "¡Viaje en Curso!",
                    message = "El recorrido hacia ${trip.route} ha comenzado."
                )
            }
            Trip.STATUS_COMPLETED -> {
                notificationHelper.sendNotification(
                    title = "¡Viaje Finalizado!",
                    message = "El viaje ha finalizado con éxito. Tarifa: ${trip.estimatedFare} COP."
                )
            }
            Trip.STATUS_CANCELLED -> {
                notificationHelper.sendNotification(
                    title = "Viaje Cancelado",
                    message = "El viaje en la ruta ${trip.route} fue cancelado."
                )
            }
        }
    }

    fun updateStatus(tripId: String, status: String) =
        service.updateStatus(tripId, status)

    override fun onCleared() {
        listener.remove()
    }
}
