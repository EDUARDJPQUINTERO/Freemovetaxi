package com.example.freemovetaxi.usecases

class CalculateFareUseCase {

    private val unitValue = 159

    private val flagDown = 28

    private val minimumTrip = 50

    fun execute(
        distanceMeters: Double,
        waitingSeconds: Double
    ): Int {

        val distanceUnits =
            (distanceMeters / 100).toInt()

        val waitingUnits =
            (waitingSeconds / 24).toInt()

        var totalUnits =
            flagDown +
                    distanceUnits +
                    waitingUnits

        if (totalUnits < minimumTrip) {

            totalUnits = minimumTrip

        }

        return totalUnits * unitValue

    }

}
