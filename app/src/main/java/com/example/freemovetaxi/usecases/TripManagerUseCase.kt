package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.TripModel
import com.example.freemovetaxi.repositories.TripRepository

class TripManagerUseCase(

    private val repository:
    TripRepository =
        TripRepository()

) {

    fun requestTrip(
        trip: TripModel
    ): String {

        repository.createTrip(
            trip
        )

        return "Requested"

    }

}