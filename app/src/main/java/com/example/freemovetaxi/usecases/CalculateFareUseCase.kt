package com.example.freemovetaxi.usecases

class CalculateFareUseCase {

    private val unitValue = 159     // por cada 100 m o 24 s de espera
    private val flagDown = 4500     // arranque oficial
    private val minimumTrip = 8000  // carrera mínima oficial

    fun execute(distanceMeters: Double, waitingSeconds: Double): Int {
        val units = (distanceMeters / 100).toInt() +
                (waitingSeconds / 24).toInt()
        return maxOf(minimumTrip, flagDown + units * unitValue)
    }
}
