package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.network.MapsService

class RouteRepository(

    private val mapsService:
    MapsService =
        MapsService()

) {

    fun calculateDistance(

        originLat: Double,
        originLng: Double,

        destinationLat: Double,
        destinationLng: Double

    ): Double {

        return mapsService.calculateDistance(

            originLat,
            originLng,

            destinationLat,
            destinationLng

        )

    }

}