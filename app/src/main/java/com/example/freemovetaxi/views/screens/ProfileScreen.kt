package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavController

import com.example.freemovetaxi.viewmodels.ProfileViewModel
import com.example.freemovetaxi.views.theme.TaxiBackground
import com.example.freemovetaxi.views.theme.TaxiYellow

@Composable
fun ProfileScreen(
    navController: NavController
) {

    val profileViewModel: ProfileViewModel = viewModel()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground)
            .padding(16.dp)
    ) {

        Text(
            text = "Perfil del Conductor",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor = TaxiYellow
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text =
                        "Nombre: ${
                            profileViewModel
                                .profileState
                                .name
                        }"
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Calificación: ${profileViewModel.profileState.rating} ★"
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Licencia: ${profileViewModel.profileState.licenseStatus}"
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Permisos: ${profileViewModel.profileState.permissions}"
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text =
                        "Vehículo: ${profileViewModel.profileState.vehicle}"
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Placa: ${profileViewModel.profileState.plate}"
                )

            }

        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Historial de viajes",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        profileViewModel.tripHistory.forEach {

                trip ->

            Card(

                modifier =
                    Modifier.fillMaxWidth(),

                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            TaxiYellow
                    )

            ) {

                Column(

                    modifier =
                        Modifier.padding(
                            16.dp
                        )

                ) {

                    Text(
                        text = trip.route
                    )

                    Text(
                        text = trip.fare
                    )

                }

            }

            Spacer(
                modifier = Modifier.height(
                    10.dp
                )
            )

        }

    }

}