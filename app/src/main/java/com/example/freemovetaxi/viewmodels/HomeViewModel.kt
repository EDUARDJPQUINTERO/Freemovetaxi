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

data class Destination(
    val name: String,
    val lat: Double,
    val lng: Double,
    val isAirport: Boolean = false
)

class HomeViewModel : ViewModel() {

    private val calculateFareUseCase = CalculateFareUseCase()
    private val surchargeUseCase = ApplySurchargeUseCase()
    private val routeUseCase = CalculateRouteUseCase()
    private val tripService = TripService()

    private val originLat = 4.60971
    private val originLng = -74.08175

    val destinations = listOf(
        Destination("Chapinero", 4.6486, -74.0628),
        Destination("Parque de la 93", 4.6761, -74.0483),
        Destination("Usaquén", 4.710989, -74.072092),
        Destination("Aeropuerto El Dorado", 4.7016, -74.1469, isAirport = true)
    )

    var destination by mutableStateOf<Destination?>(null)
        private set

    var requestError by mutableStateOf<String?>(null)
        private set

    var driverState by mutableStateOf(DriverUiState())
        private set

    var fareState by mutableStateOf(FareUiState())
        private set

    var mapState by mutableStateOf(MapUiState())
        private set

    fun selectDestination(d: Destination) {
        destination = d
        requestError = null
        calculateTrip(d)
        loadDriver()
    }

    private fun loadDriver() {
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

    private fun calculateTrip(d: Destination) {
        val distance = routeUseCase.execute(
            originLat = originLat,
            originLng = originLng,
            destinationLat = d.lat,
            destinationLng = d.lng
        )

        val baseFare = calculateFareUseCase.execute(
            distanceMeters = distance,
            waitingSeconds = 60.0
        )

        val finalFare = surchargeUseCase.execute(
            baseFare = baseFare,
            airport = d.isAirport,
            night = true, // provisional
            doorToDoor = false
        )

        fareState = FareUiState(
            distanceMeters = distance,
            baseFare = baseFare,
            finalFare = finalFare,
            airportSurcharge = d.isAirport,
            nightSurcharge = true
        )
    }

    fun requestTrip(passengerName: String) {
        val d = destination ?: return
        if (!driverState.available) return
        requestError = null
        tripService.requestTrip(
            passengerName = passengerName,
            driverUid = driverState.uid,
            driverName = driverState.name,
            route = "Centro → ${d.name}",
            fare = fareState.finalFare.toLong()
        ) { result ->
            result.onSuccess {
                destination = null
                driverState = DriverUiState()
                fareState = FareUiState()
            }
            result.onFailure { requestError = "No se pudo solicitar el viaje" }
        }
    }
}