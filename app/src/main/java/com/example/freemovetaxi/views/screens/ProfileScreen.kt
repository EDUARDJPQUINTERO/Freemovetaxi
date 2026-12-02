package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.viewmodels.SessionViewModel
import com.example.freemovetaxi.viewmodels.TripsViewModel
import com.example.freemovetaxi.views.theme.TaxiBackground
import com.example.freemovetaxi.views.theme.TaxiYellow

@Composable
fun ProfileScreen(
    navController: NavController
) {
    val sessionViewModel: SessionViewModel = viewModel()
    val tripsViewModel: TripsViewModel = viewModel()
    val user = sessionViewModel.profile
    val myTrips = tripsViewModel.trips

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        TextButton(onClick = { navController.popBackStack() }) {
            Text("← Volver")
        }

        Text(
            text = "Mi cuenta",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = TaxiYellow)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Nombre: ${user.name.ifBlank { "—" }}",
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text("Correo: ${user.email.ifBlank { "—" }}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Teléfono: ${user.phone.ifBlank { "—" }}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Rol: ${if (user.isDriver) "Conductor" else "Pasajero"}")
            }
        }

        if (user.isDriver) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Datos del conductor",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = TaxiYellow)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Licencia: ${user.license.ifBlank { "Registrada" }}")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Vehículo: ${user.vehicle.ifBlank { "Registrado" }}")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Placa: ${user.plate.ifBlank { "—" }}")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Historial de viajes",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (myTrips.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = TaxiYellow)
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    Text("No tienes viajes registrados aún.")
                }
            }
        } else {
            myTrips.forEach { trip ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = TaxiYellow)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Ruta: ${trip.route}",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (user.isDriver) "Pasajero: ${trip.passengerName.ifBlank { "Sin nombre" }}"
                            else "Conductor: ${trip.driverName.ifBlank { "Sin asignar" }}"
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Estado: ${trip.statusLabel()}")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Tarifa: ${trip.estimatedFare} COP",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}
