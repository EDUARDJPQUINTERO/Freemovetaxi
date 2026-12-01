package com.example.freemovetaxi.viewmodels.states

data class DriverProfileUiState(

    val uid: String = "",

    val name: String = "",

    val rating: Double = 0.0,

    val licenseStatus: String = "",

    val permissions: String = "",

    val vehicle: String = "",

    val plate: String = "",

    val active: Boolean = false

)
