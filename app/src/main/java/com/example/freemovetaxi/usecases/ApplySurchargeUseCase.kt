package com.example.freemovetaxi.usecases

class ApplySurchargeUseCase {

    // Verificar contra la tabla del Decreto 042 de 2026
    private val airportSurcharge = 8000
    private val nightSurcharge = 3800
    private val doorToDoorSurcharge = 1400

    fun execute(
        baseFare: Int,
        airport: Boolean,
        night: Boolean,
        doorToDoor: Boolean
    ): Int =
        baseFare +
                (if (airport) airportSurcharge else 0) +
                (if (night) nightSurcharge else 0) +
                (if (doorToDoor) doorToDoorSurcharge else 0)
}