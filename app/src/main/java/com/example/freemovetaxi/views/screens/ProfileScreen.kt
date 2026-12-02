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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.viewmodels.ProfileViewModel
import com.example.freemovetaxi.viewmodels.SessionViewModel
import com.example.freemovetaxi.views.theme.TaxiBackground
import com.example.freemovetaxi.views.theme.TaxiYellow

@Composable
fun ProfileScreen(
    navController: NavController
) {
    val profileViewModel: ProfileViewModel = viewModel()
    val sessionViewModel: SessionViewModel = viewModel()
    val user = sessionViewModel.profile
    val driver = profileViewModel.profileState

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
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = TaxiYellow)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nombre: ${user.name.ifBlank { "—" }}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Correo: ${user.email.ifBlank { "—" }}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Teléfono: ${user.phone.ifBlank { "—" }}")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Datos del conductor",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = TaxiYellow)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nombre: ${driver.name}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Calificación: ${driver.rating} ★")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Licencia: ${driver.licenseStatus}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Permisos: ${driver.permissions}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Vehículo: ${driver.vehicle}")
                Spacer(modifier = Modifier.height(6.dp))
                Text("Placa: ${driver.plate}")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Historial de viajes",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        profileViewModel.tripHistory.forEach { trip ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = TaxiYellow)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(trip.route)
                    Text(trip.fare)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}