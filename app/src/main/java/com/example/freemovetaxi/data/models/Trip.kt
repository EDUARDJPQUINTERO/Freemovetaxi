package com.example.freemovetaxi.data.models

data class Trip(
    val id: String = "",
    val passengerUid: String = "",
    val passengerName: String = "",
    val driverUid: String = "",
    val driverName: String = "",
    val route: String = "",
    val estimatedFare: Long = 0L,
    val status: String = STATUS_REQUESTED,
    val createdAt: Long = 0L
) {
    val isActive: Boolean get() = status in ACTIVE

    fun statusLabel(): String = when (status) {
        STATUS_REQUESTED -> "Esperando al conductor"
        STATUS_ACCEPTED -> "Aceptado"
        STATUS_IN_PROGRESS -> "En curso"
        STATUS_COMPLETED -> "Finalizado"
        STATUS_CANCELLED -> "Cancelado"
        else -> status
    }

    companion object {
        const val STATUS_REQUESTED = "requested"
        const val STATUS_ACCEPTED = "accepted"
        const val STATUS_IN_PROGRESS = "in_progress"
        const val STATUS_COMPLETED = "completed"
        const val STATUS_CANCELLED = "cancelled"
        val ACTIVE = listOf(STATUS_REQUESTED, STATUS_ACCEPTED, STATUS_IN_PROGRESS)
    }
}

data class TripMessage(
    val id: String = "",
    val senderId: String = "",
    val text: String = "",
    val createdAt: Long = 0L
)

data class DriverInfo(
    val uid: String,
    val name: String,
    val vehicle: String,
    val plate: String,
    val rating: Double
)