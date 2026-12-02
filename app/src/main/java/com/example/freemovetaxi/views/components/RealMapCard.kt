package com.example.freemovetaxi.views.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height

import androidx.compose.runtime.Composable

import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition

import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.*

@Composable
fun RealMapCard(

    latitude: Double,

    longitude: Double

) {

    val singapore = LatLng(
        latitude,
        longitude
    )

    val cameraPositionState =
        rememberCameraPositionState {

            position = CameraPosition.fromLatLngZoom(
                singapore,
                14f
            )

        }

    GoogleMap(

        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),

        cameraPositionState =
            cameraPositionState

    ) {

        Marker(
            state = remember(singapore) {
                MarkerState(position = singapore)
            },
            title = "Ubicación actual"
        )

    }

}