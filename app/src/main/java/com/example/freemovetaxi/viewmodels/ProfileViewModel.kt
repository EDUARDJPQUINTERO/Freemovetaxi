package com.example.freemovetaxi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel
import com.example.freemovetaxi.usecases.GetDriverProfileUseCase

import com.example.freemovetaxi.viewmodels.states.DriverProfileUiState
import com.example.freemovetaxi.viewmodels.states.TripHistoryUiState

class ProfileViewModel : ViewModel() {

    var profileState by mutableStateOf(
        DriverProfileUiState()
    )
        private set

    var tripHistory by mutableStateOf(

        listOf<TripHistoryUiState>()

    )
        private set
    private val getDriverProfileUseCase =
        GetDriverProfileUseCase()
    init {

        loadProfile()

        loadTripHistory()

    }

    private fun loadProfile() {

        val driver =

            getDriverProfileUseCase
                .execute()

        profileState =

            profileState.copy(

                uid =
                    driver.uid,

                name =
                    driver.name,

                rating =
                    driver.rating,

                licenseStatus =
                    driver.license,

                permissions =
                    if(driver.documentsUpdated)
                        "Al día"
                    else
                        "Pendientes",

                vehicle =
                    "Hyundai Grand i10",

                plate =
                    "ABC-123",

                active =
                    driver.active

            )

    }
    private fun loadTripHistory() {

        tripHistory = listOf(

            TripHistoryUiState(

                route =
                    "Centro → Chapinero",

                fare =
                    "$14.000 COP"

            ),

            TripHistoryUiState(

                route =
                    "Centro → Aeropuerto",

                fare =
                    "$25.000 COP"

            )

        )

    }

}