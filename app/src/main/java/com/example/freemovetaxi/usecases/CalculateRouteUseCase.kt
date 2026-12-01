package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.RouteRepository

class CalculateRouteUseCase(

    private val repository:
    RouteRepository =
        RouteRepository()

) {

    fun execute(

        originLat: Double,
        originLng: Double,

        destinationLat: Double,
        destinationLng: Double

    ): Double {

        return repository.calculateDistance(

            originLat,
            originLng,

            destinationLat,
            destinationLng

        )

    }

}