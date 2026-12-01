package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.models.TripModel

class TripRepository {

    private val trips =
        mutableListOf<TripModel>()

    fun createTrip(
        trip: TripModel
    ) {

        trips.add(
            trip
        )

    }

    fun getTrips() :
            List<TripModel> {

        return trips

    }
    fun getTripById(
        tripId: String
    ): TripModel? {

        return trips.find {

            it.id == tripId

        }

    }
}