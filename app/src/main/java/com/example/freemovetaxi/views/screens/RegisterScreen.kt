package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freemovetaxi.R
import com.example.freemovetaxi.navigation.Routes
import com.example.freemovetaxi.viewmodels.RegisterViewModel
import com.example.freemovetaxi.views.components.TaxiButton
import com.example.freemovetaxi.views.theme.TaxiBackground
import com.example.freemovetaxi.views.theme.TaxiBlack
import com.example.freemovetaxi.views.theme.TaxiYellow

@Composable
fun RegisterScreen(
    navController: NavController
) {
    val registerViewModel: RegisterViewModel = viewModel()

    var isDriver by remember { mutableStateOf(false) }
    var license by remember { mutableStateOf("") }
    var plate by remember { mutableStateOf("") }
    var vehicle by remember { mutableStateOf("") }

    LaunchedEffect(registerViewModel.authState.isAuthenticated) {
        if (registerViewModel.authState.isAuthenticated) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.LOGIN) { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground)
            .systemBarsPadding()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.freemove_logo),
                contentDescription = "FreeMove Taxi Logo",
                modifier = Modifier
                    .fillMaxWidth(0.65f)
                    .heightIn(max = 140.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Crear cuenta en FreeMove",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TaxiBlack
            )

            Spacer(modifier = Modifier.height(20.dp))

            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = TaxiBackground,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (!isDriver) TaxiYellow else TaxiBackground,
                                contentColor = TaxiBlack
                            ),
                            onClick = { isDriver = false }
                        ) {
                            Text("Pasajero", fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.width(4.dp))

                        Button(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isDriver) TaxiYellow else TaxiBackground,
                                contentColor = TaxiBlack
                            ),
                            onClick = { isDriver = true }
                        ) {
                            Text("Conductor", fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = registerViewModel.name,
                        onValueChange = { registerViewModel.updateName(it) },
                        label = { Text("Nombre completo") },
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = registerViewModel.email,
                        onValueChange = { registerViewModel.updateEmail(it) },
                        label = { Text("Correo electrónico") },
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = registerViewModel.password,
                        onValueChange = { registerViewModel.updatePassword(it) },
                        label = { Text("Contraseña (mínimo 6 caracteres)") },
                        visualTransformation = PasswordVisualTransformation(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = registerViewModel.phone,
                        onValueChange = { registerViewModel.updatePhone(it) },
                        label = { Text("Número telefónico") },
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    if (isDriver) {
                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = license,
                            onValueChange = { license = it },
                            label = { Text("Número de licencia") },
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = vehicle,
                            onValueChange = { vehicle = it },
                            label = { Text("Vehículo (ej. Hyundai i10)") },
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = plate,
                            onValueChange = { plate = it },
                            label = { Text("Placa del vehículo") },
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true
                        )
                    }

                    registerViewModel.authState.error?.let { errorMessage ->
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = errorMessage,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    TaxiButton(text = "Registrarse") {
                        registerViewModel.register(isDriver, license, plate, vehicle)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    TextButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Text(
                            text = "← Volver al inicio de sesión",
                            fontWeight = FontWeight.SemiBold,
                            color = TaxiBlack
                        )
                    }
                }
            }
        }
    }
}
