package com.example.freemovetaxi.viewmodels.states

data class TripUiState(

    val origin: String = "",

    val destination: String = "",

    val status: String = "Pending",

    val driverAssigned: Boolean = false,

    val driverName: String = "",

    val isLoading: Boolean = false

)