package com.example.freemovetaxi.data.models

data class DriverModel(

    val uid: String = "",

    val name: String = "",

    val license: String = "",

    val rating: Double = 0.0,

    val active: Boolean = true,

    val documentsUpdated: Boolean = true,

    val vehicle: VehicleModel =
        VehicleModel()

)