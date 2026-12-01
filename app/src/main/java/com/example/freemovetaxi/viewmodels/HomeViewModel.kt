package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel

import com.example.freemovetaxi.usecases.ApplySurchargeUseCase
import com.example.freemovetaxi.usecases.AssignDriverUseCase
import com.example.freemovetaxi.usecases.CalculateFareUseCase
import com.example.freemovetaxi.usecases.TripManagerUseCase

import com.example.freemovetaxi.viewmodels.states.DriverUiState
import com.example.freemovetaxi.viewmodels.states.FareUiState
import com.example.freemovetaxi.viewmodels.states.TripUiState

class HomeViewModel : ViewModel() {

    private val calculateFareUseCase =
        CalculateFareUseCase()

    private val surchargeUseCase =
        ApplySurchargeUseCase()

    private val assignDriverUseCase =
        AssignDriverUseCase()

    private val tripManagerUseCase =
        TripManagerUseCase()
    var tripState by mutableStateOf(
        TripUiState()
    )
        private set

    var driverState by mutableStateOf(
        DriverUiState()
    )
        private set

    var fareState by mutableStateOf(
        FareUiState()
    )
        private set

    init {

        calculateTrip()

        requestTrip()

        loadDriver()

    }

    fun requestTrip() {

        val status =
            tripManagerUseCase.requestTrip()

        tripState =
            tripState.copy(
                status = status
            )

    }

    fun loadDriver() {

        driverState =
            DriverUiState(
                name = "Carlos Rodríguez",
                rating = 4.9,
                available = true
            )

    }

    fun calculateTrip() {

        val baseFare =
            calculateFareUseCase.execute(
                distanceMeters = 3000.0,
                waitingSeconds = 60.0
            )

        val finalFare =
            surchargeUseCase.execute(
                baseFare = baseFare,
                airport = false,
                night = true,
                doorToDoor = false
            )

        fareState =
            fareState.copy(
                baseFare = baseFare,
                finalFare = finalFare,
                nightSurcharge = true
            )

    }

}