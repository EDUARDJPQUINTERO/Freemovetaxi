package com.example.freemovetaxi.viewmodels.states

data class FareUiState(

    val distanceMeters: Double = 0.0,

    val baseFare: Int = 0,

    val finalFare: Int = 0,

    val airportSurcharge: Boolean = false,

    val nightSurcharge: Boolean = false,

    val doorToDoor: Boolean = false

)