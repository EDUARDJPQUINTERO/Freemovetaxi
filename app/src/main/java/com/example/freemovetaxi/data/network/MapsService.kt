package com.example.freemovetaxi.data.network

import kotlin.math.*

class MapsService {

    fun calculateDistance(

        originLat: Double,
        originLng: Double,

        destinationLat: Double,
        destinationLng: Double

    ): Double {

        val earthRadius = 6371000.0

        val dLat =
            Math.toRadians(
                destinationLat - originLat
            )

        val dLng =
            Math.toRadians(
                destinationLng - originLng
            )

        val a =
            sin(dLat / 2).pow(2) +
                    cos(Math.toRadians(originLat)) *
                    cos(Math.toRadians(destinationLat)) *
                    sin(dLng / 2).pow(2)

        val c =
            2 * atan2(
                sqrt(a),
                sqrt(1 - a)
            )

        return earthRadius * c

    }

}