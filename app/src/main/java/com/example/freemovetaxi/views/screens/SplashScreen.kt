package com.example.freemovetaxi.views.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController

import com.example.freemovetaxi.navigation.Routes

import kotlinx.coroutines.delay
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.res.painterResource
import com.example.freemovetaxi.views.theme.TaxiBackground
import androidx.compose.foundation.background
import com.example.freemovetaxi.R
import com.example.freemovetaxi.usecases.HasSessionUseCase

private val hasSessionUseCase =
    HasSessionUseCase()
@Composable
fun SplashScreen(
    navController: NavController
) {

    LaunchedEffect(Unit) {

        delay(2000)

        val hasSession =

            hasSessionUseCase.execute()

        if (hasSession) {

            navController.navigate(
                Routes.HOME
            ) {

                popUpTo(
                    Routes.SPLASH
                ) {
                    inclusive = true
                }

            }

        } else {

            navController.navigate(
                Routes.LOGIN
            ) {

                popUpTo(
                    Routes.SPLASH
                ) {
                    inclusive = true
                }

            }

        }

    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TaxiBackground),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(
                    id = R.drawable.freemove_logo
                ),
                contentDescription = "FreeMove Taxi Logo"
            )

        }

    }

}