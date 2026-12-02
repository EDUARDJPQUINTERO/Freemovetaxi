package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.data.models.TripModel

import com.example.freemovetaxi.usecases.ApplySurchargeUseCase
import com.example.freemovetaxi.usecases.AssignDriverUseCase
import com.example.freemovetaxi.usecases.CalculateFareUseCase
import com.example.freemovetaxi.usecases.CalculateRouteUseCase
import com.example.freemovetaxi.usecases.NotificationUseCase
import com.example.freemovetaxi.usecases.TripManagerUseCase
import com.example.freemovetaxi.viewmodels.states.CurrentTripUiState

import com.example.freemovetaxi.viewmodels.states.DriverUiState
import com.example.freemovetaxi.viewmodels.states.FareUiState
import com.example.freemovetaxi.viewmodels.states.TripUiState
import com.example.freemovetaxi.viewmodels.states.MapUiState
import com.example.freemovetaxi.viewmodels.states.NotificationUiState

class HomeViewModel : ViewModel() {

    private val calculateFareUseCase =
        CalculateFareUseCase()

    private val surchargeUseCase =
        ApplySurchargeUseCase()

    private val assignDriverUseCase =
        AssignDriverUseCase()

    private val tripManagerUseCase =
        TripManagerUseCase()
    private val routeUseCase =
        CalculateRouteUseCase()
    private val notificationUseCase =
        NotificationUseCase()
    var notificationState by mutableStateOf(
        NotificationUiState()
    )
        private set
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
    var mapState by mutableStateOf(
        MapUiState()
    )
        private set

    var currentTrip by mutableStateOf(
        CurrentTripUiState()
    )
        private set
    init {

        loadDriver()

        calculateTrip()

        requestTrip()


    }

    fun requestTrip() {
        val tripId =

            "TRIP${
                System.currentTimeMillis()
            }"
        val status =

            tripManagerUseCase
                .requestTrip(

                    TripModel(

                        id = tripId,

                        driverUid =
                            driverState.uid,

                        estimatedFare =
                            fareState.finalFare.toDouble()

                    )

                )

        notificationState =

            NotificationUiState(

                title = "Viaje",

                message =
                    notificationUseCase
                        .tripRequested()

            )

        currentTrip =

            CurrentTripUiState(

                tripId = tripId,

                driverName =
                    driverState.name,

                fare =
                    fareState.finalFare,

                status = status

            )

    }

    fun loadDriver() {

        driverState =

            DriverUiState(

                uid = "DRIVER001",

                name = "Carlos Rodríguez",

                rating = 4.9,

                available = true,

                licenseStatus = "Permisos al día",

                vehicle = "Hyundai Grand i10"

            )

    }

    fun calculateTrip() {

        val distance =

            routeUseCase.execute(

                originLat = 4.60971,
                originLng = -74.08175,

                destinationLat = 4.710989,
                destinationLng = -74.072092

            )

        val baseFare =

            calculateFareUseCase.execute(

                distanceMeters = distance,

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

            FareUiState(

                distanceMeters = distance,

                baseFare = baseFare,

                finalFare = finalFare,

                nightSurcharge = true

            )

    }

    fun calculateDistance(): Double {

        return routeUseCase.execute(

            4.60971,
            -74.08175,

            4.710989,
            -74.072092

        )

    }

}