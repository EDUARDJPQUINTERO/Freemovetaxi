package com.example.freemovetaxi.data.models

import com.example.freemovetaxi.data.enums.TripStatus

data class TripModel(

    val id: String = "",

    val passengerUid: String = "",

    val driverUid: String = "",

    val origin: String = "",

    val destination: String = "",

    val distanceMeters: Double = 0.0,

    val estimatedFare: Double = 0.0,

    val tripStatus: TripStatus =
        TripStatus.PENDING

)