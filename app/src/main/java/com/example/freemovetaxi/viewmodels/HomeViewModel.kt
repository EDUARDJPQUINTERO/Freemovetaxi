package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.data.network.TripService
import com.example.freemovetaxi.usecases.ApplySurchargeUseCase
import com.example.freemovetaxi.usecases.CalculateFareUseCase
import com.example.freemovetaxi.usecases.CalculateRouteUseCase
import com.example.freemovetaxi.viewmodels.states.DriverUiState
import com.example.freemovetaxi.viewmodels.states.FareUiState
import com.example.freemovetaxi.viewmodels.states.MapUiState

class HomeViewModel : ViewModel() {

    private val calculateFareUseCase = CalculateFareUseCase()
    private val surchargeUseCase = ApplySurchargeUseCase()
    private val routeUseCase = CalculateRouteUseCase()
    private val tripService = TripService()

    var requestError by mutableStateOf<String?>(null)
        private set

    var driverState by mutableStateOf(DriverUiState())
        private set

    var fareState by mutableStateOf(FareUiState())
        private set

    var mapState by mutableStateOf(MapUiState())
        private set

    init {
        loadDriver()
        calculateTrip()
    }

    fun loadDriver() {
        tripService.findAvailableDriver { result ->
            result.onSuccess { driver ->
                driverState =
                    if (driver == null) {
                        DriverUiState(available = false)
                    } else {
                        DriverUiState(
                            uid = driver.uid,
                            name = driver.name,
                            rating = driver.rating,
                            available = true,
                            licenseStatus = "Registro en verificación",
                            vehicle = "${driver.vehicle} · ${driver.plate}"
                        )
                    }
            }
            result.onFailure {
                requestError = "No se pudo consultar conductores"
            }
        }
    }

    fun requestTrip(passengerName: String) {
        if (!driverState.available) return
        requestError = null
        tripService.requestTrip(
            passengerName = passengerName,
            driverUid = driverState.uid,
            driverName = driverState.name,
            route = "Centro → Usaquén", // provisional, hasta tener el algoritmo de ruta
            fare = fareState.finalFare.toLong()
        ) { result ->
            result.onFailure { requestError = "No se pudo solicitar el viaje" }
        }
    }

    fun calculateTrip() {
        val distance = routeUseCase.execute(
            originLat = 4.60971,
            originLng = -74.08175,
            destinationLat = 4.710989,
            destinationLng = -74.072092
        )

        val baseFare = calculateFareUseCase.execute(
            distanceMeters = distance,
            waitingSeconds = 60.0
        )

        val finalFare = surchargeUseCase.execute(
            baseFare = baseFare,
            airport = false,
            night = true,
            doorToDoor = false
        )

        fareState = FareUiState(
            distanceMeters = distance,
            baseFare = baseFare,
            finalFare = finalFare,
            nightSurcharge = true
        )
    }
}