package com.example.urbaneye.ui.map

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.viewmodel.MapViewModel

import androidx.compose.runtime.Composable
import com.example.urbaneye.data.model.MapMode

import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun GoogleMapView(

    mapMode: MapMode

) {

    val viewModel: MapViewModel = viewModel()

    val complaints = viewModel.complaints

    val naviMumbai = LatLng(

        19.0330,
        73.0297

    )

    val cameraPositionState = rememberCameraPositionState {

        position = CameraPosition.fromLatLngZoom(

            naviMumbai,
            13f

        )

    }

    GoogleMap(

        cameraPositionState = cameraPositionState,

        uiSettings = MapUiSettings(

            zoomControlsEnabled = false,

            myLocationButtonEnabled = false,

            compassEnabled = true

        ),

        properties = MapProperties(

            isMyLocationEnabled = true

        )

    ) {

        complaints.forEach { complaint ->
            val markerColor = when (complaint.status) {

                "Pending" -> BitmapDescriptorFactory.HUE_RED

                "Assigned" -> BitmapDescriptorFactory.HUE_YELLOW

                "In Progress" -> BitmapDescriptorFactory.HUE_ORANGE

                "Resolved" -> BitmapDescriptorFactory.HUE_GREEN

                else -> BitmapDescriptorFactory.HUE_AZURE

            }

            Marker(

                state = MarkerState(

                    position = LatLng(

                        complaint.latitude,

                        complaint.longitude

                    )

                ),

                title = complaint.title,

                snippet = complaint.status,

                icon = BitmapDescriptorFactory.defaultMarker(

                    markerColor

                )

                )

        }

    }

}