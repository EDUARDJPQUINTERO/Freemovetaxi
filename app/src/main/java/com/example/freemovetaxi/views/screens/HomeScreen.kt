package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.navigation.Routes
import com.example.freemovetaxi.viewmodels.HomeViewModel
import com.example.freemovetaxi.viewmodels.SessionViewModel
import com.example.freemovetaxi.viewmodels.TripsViewModel
import com.example.freemovetaxi.viewmodels.states.MapUiState
import com.example.freemovetaxi.views.components.DriverCard
import com.example.freemovetaxi.views.components.HomeTopBar
import com.example.freemovetaxi.views.components.InfoCard
import com.example.freemovetaxi.views.components.RealMapCard
import com.example.freemovetaxi.views.components.TaxiButton
import com.example.freemovetaxi.views.theme.TaxiBlack

@Composable
fun HomeScreen(navController: NavController) {

    val session: SessionViewModel = viewModel()
    val tripsViewModel: TripsViewModel = viewModel()

    Scaffold(
        topBar = {
            HomeTopBar(
                name = session.profile.name,
                email = session.profile.email,
                onProfile = { navController.navigate(Routes.PROFILE) },
                onLogout = {
                    session.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
    ) { padding ->
        when {
            !session.isLoaded -> Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            session.profile.isDriver -> DriverContent(
                navController, tripsViewModel, Modifier.padding(padding)
            )

            else -> PassengerContent(
                navController, session.profile, tripsViewModel, Modifier.padding(padding)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PassengerContent(
    navController: NavController,
    profile: UserProfile,
    trips: TripsViewModel,
    modifier: Modifier
) {
    val homeViewModel: HomeViewModel = viewModel()
    val trip = trips.activeTrip
    val destination = homeViewModel.destination

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(text = "Tu movilidad segura", color = TaxiBlack)

        Spacer(modifier = Modifier.height(12.dp))

        RealMapCard(
            latitude = homeViewModel.mapState.latitude,
            longitude = homeViewModel.mapState.longitude
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (trip != null) {
            InfoCard(
                title = "Viaje actual",
                content = "Conductor: ${trip.driverName}\n" +
                        "Destino: ${trip.route}\n" +
                        "Estado: ${trip.statusLabel()}\n" +
                        "Tarifa: ${trip.estimatedFare} COP"
            )

            Spacer(modifier = Modifier.height(8.dp))

            TaxiButton(text = "Abrir chat") {
                navController.navigate(Routes.chat(trip.id))
            }

            if (trip.status == Trip.STATUS_REQUESTED || trip.status == Trip.STATUS_ACCEPTED) {
                Spacer(modifier = Modifier.height(8.dp))
                TaxiButton(text = "Cancelar viaje") {
                    trips.updateStatus(trip.id, Trip.STATUS_CANCELLED)
                }
            }
        } else {
            Text(
                text = "¿A dónde vas?",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                homeViewModel.destinations.forEach { d ->
                    FilterChip(
                        selected = destination == d,
                        onClick = { homeViewModel.selectDestination(d) },
                        label = { Text(d.name) }
                    )
                }
            }

            if (destination != null) {
                Spacer(modifier = Modifier.height(12.dp))

                InfoCard(
                    title = "Tarifa estimada",
                    content = "${homeViewModel.fareState.finalFare} COP\n" +
                            "${homeViewModel.fareState.distanceMeters.toInt()} m"
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (homeViewModel.driverState.available) {
                    DriverCard(
                        name = homeViewModel.driverState.name,
                        rating = homeViewModel.driverState.rating,
                        licenseStatus = homeViewModel.driverState.licenseStatus,
                        vehicle = homeViewModel.driverState.vehicle
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    TaxiButton(text = "Solicitar viaje") {
                        homeViewModel.requestTrip(profile.name)
                    }
                } else {
                    Text("No hay conductores disponibles por ahora")
                }
            }
        }

        homeViewModel.requestError?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
private fun DriverContent(
    navController: NavController,
    trips: TripsViewModel,
    modifier: Modifier
) {
    val active = trips.trips.filter { it.isActive }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        val map = MapUiState()
        RealMapCard(latitude = map.latitude, longitude = map.longitude)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Solicitudes y viajes activos",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (active.isEmpty()) {
            Text("No tienes viajes activos. Las solicitudes nuevas aparecerán aquí.")
        }

        active.forEach { trip ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Pasajero: ${trip.passengerName}",
                        fontWeight = FontWeight.Bold
                    )
                    Text(trip.route)
                    Text("${trip.estimatedFare} COP · ${trip.statusLabel()}")

                    Spacer(modifier = Modifier.height(8.dp))

                    when (trip.status) {
                        Trip.STATUS_REQUESTED -> TaxiButton(text = "Aceptar") {
                            trips.updateStatus(trip.id, Trip.STATUS_ACCEPTED)
                        }
                        Trip.STATUS_ACCEPTED -> TaxiButton(text = "Iniciar viaje") {
                            trips.updateStatus(trip.id, Trip.STATUS_IN_PROGRESS)
                        }
                        Trip.STATUS_IN_PROGRESS -> TaxiButton(text = "Finalizar viaje") {
                            trips.updateStatus(trip.id, Trip.STATUS_COMPLETED)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    TaxiButton(text = "Abrir chat") {
                        navController.navigate(Routes.chat(trip.id))
                    }

                    if (trip.status != Trip.STATUS_IN_PROGRESS) {
                        Spacer(modifier = Modifier.height(8.dp))
                        TaxiButton(text = "Rechazar / cancelar") {
                            trips.updateStatus(trip.id, Trip.STATUS_CANCELLED)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}