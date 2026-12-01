package com.example.freemovetaxi.viewmodels.states

data class DriverUiState(

    val uid: String = "",

    val name: String = "",

    val rating: Double = 0.0,

    val available: Boolean = false,

    val licenseStatus: String = "",

    val vehicle: String = ""

)