package com.example.freemovetaxi.usecases

class ApplySurchargeUseCase {

    fun execute(
        baseFare: Int,
        airport: Boolean,
        night: Boolean,
        doorToDoor: Boolean
    ): Int {

        var total = baseFare

        if (airport) {

            total += 8000

        }

        if (night) {

            total += 3800

        }

        if (doorToDoor) {

            total += 1400

        }

        return total

    }

}