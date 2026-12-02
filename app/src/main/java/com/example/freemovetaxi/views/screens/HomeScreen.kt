package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.data.models.Trip
import com.example.freemovetaxi.data.models.UserProfile
import com.example.freemovetaxi.navigation.Routes
import com.example.freemovetaxi.viewmodels.HomeViewModel
import com.example.freemovetaxi.viewmodels.SessionViewModel
import com.example.freemovetaxi.viewmodels.TripsViewModel
import com.example.freemovetaxi.viewmodels.states.MapUiState
import com.example.freemovetaxi.views.components.*
import com.example.freemovetaxi.views.theme.TaxiBlack
import com.example.freemovetaxi.views.theme.TaxiYellow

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
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = TaxiYellow)
            }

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
        Text(
            text = "Tu movilidad rápida y segura",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TaxiBlack
        )

        Spacer(modifier = Modifier.height(12.dp))

        RealMapCard(
            latitude = homeViewModel.mapState.latitude,
            longitude = homeViewModel.mapState.longitude
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (trip != null) {
            InfoCard(
                title = "Viaje actual",
                content = "Conductor: ${trip.driverName}\n" +
                        "Destino: ${trip.route}\n" +
                        "Estado: ${trip.statusLabel()}\n" +
                        "Tarifa: ${trip.estimatedFare} COP"
            )

            Spacer(modifier = Modifier.height(12.dp))

            TaxiButton(text = "Abrir chat del viaje") {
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
                text = "¿A dónde deseas ir hoy?",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                homeViewModel.destinations.forEach { d ->
                    FilterChip(
                        selected = destination == d,
                        onClick = { homeViewModel.selectDestination(d) },
                        label = { Text(d.name, fontWeight = FontWeight.SemiBold) },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TaxiYellow,
                            selectedLabelColor = TaxiBlack
                        )
                    )
                }
            }

            if (destination != null) {
                Spacer(modifier = Modifier.height(14.dp))

                InfoCard(
                    title = "Tarifa Estimada",
                    content = "${homeViewModel.fareState.finalFare} COP\n" +
                            "Distancia: ${(homeViewModel.fareState.distanceMeters / 1000).let { "%.1f".format(it) }} km"
                )

                Spacer(modifier = Modifier.height(14.dp))

                if (homeViewModel.driverState.available) {
                    DriverCard(
                        name = homeViewModel.driverState.name,
                        rating = homeViewModel.driverState.rating,
                        licenseStatus = homeViewModel.driverState.licenseStatus,
                        vehicle = homeViewModel.driverState.vehicle
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    TaxiButton(text = "Solicitar Viaje Ahora") {
                        homeViewModel.requestTrip(profile.name)
                    }
                } else {
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Box(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Buscando conductores disponibles...",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        homeViewModel.requestError?.let {
            Spacer(modifier = Modifier.height(10.dp))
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

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Solicitudes y viajes activos",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (active.isEmpty()) {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "No tienes viajes activos por el momento. Las nuevas solicitudes de pasajeros aparecerán aquí.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        active.forEach { trip ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Pasajero: ${trip.passengerName}",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Ruta: ${trip.route}")
                    Text(
                        text = "${trip.estimatedFare} COP · ${trip.statusLabel()}",
                        fontWeight = FontWeight.SemiBold,
                        color = TaxiBlack
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    when (trip.status) {
                        Trip.STATUS_REQUESTED -> TaxiButton(text = "Aceptar solicitud") {
                            trips.updateStatus(trip.id, Trip.STATUS_ACCEPTED)
                        }
                        Trip.STATUS_ACCEPTED -> TaxiButton(text = "Iniciar recorrido") {
                            trips.updateStatus(trip.id, Trip.STATUS_IN_PROGRESS)
                        }
                        Trip.STATUS_IN_PROGRESS -> TaxiButton(text = "Finalizar viaje") {
                            trips.updateStatus(trip.id, Trip.STATUS_COMPLETED)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    TaxiButton(text = "Abrir chat del viaje") {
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
