package com.example.urbaneye.ui.heatmap

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.viewmodel.MapViewModel

import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapEffect
import com.google.maps.android.compose.rememberCameraPositionState

import com.google.maps.android.heatmaps.HeatmapTileProvider
import com.google.android.gms.maps.model.TileOverlayOptions

@Composable
fun HeatMapView() {

    val viewModel: MapViewModel = viewModel()

    val complaints = viewModel.complaints

    val cameraPositionState = rememberCameraPositionState()

    GoogleMap(

        cameraPositionState = cameraPositionState

    ) {

        MapEffect(complaints) { googleMap ->

            googleMap.moveCamera(

                CameraUpdateFactory.newLatLngZoom(

                    LatLng(

                        19.0330,

                        73.0297

                    ),

                    12f

                )

            )

            googleMap.clear()

            val latLngs = complaints.map {

                LatLng(

                    it.latitude,

                    it.longitude

                )

            }

            if (latLngs.isNotEmpty()) {

                val provider =

                    HeatmapTileProvider.Builder()

                        .data(latLngs)

                        .build()

                googleMap.addTileOverlay(

                    TileOverlayOptions()

                        .tileProvider(provider)

                )

            }

        }

    }

}