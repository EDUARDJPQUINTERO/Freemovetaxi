package com.example.freemovetaxi.viewmodels.states

data class CurrentTripUiState(

    val tripId: String = "",

    val driverName: String = "",

    val fare: Int = 0,

    val status: String = "Pending"

)