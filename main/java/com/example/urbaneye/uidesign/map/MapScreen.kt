package com.example.urbaneye.ui.map

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.urbaneye.data.model.MapMode
import com.example.urbaneye.ui.heatmap.HeatMapView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(

    navController: NavController

) {

    var mapMode by remember {

        mutableStateOf(MapMode.PINS)

    }

    Scaffold(

        modifier = Modifier.fillMaxSize()

    ) { padding ->

        Box(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {

            if (mapMode == MapMode.PINS) {

                GoogleMapView(

                    mapMode = mapMode

                )

            } else {

                HeatMapView()

            }
            MapTopBar(

                modifier = Modifier.align(Alignment.TopCenter)

            )

            MapModeToggle(

                modifier = Modifier.align(Alignment.BottomCenter),

                currentMode = mapMode,

                onModeChanged = {

                    mapMode = it

                }

            )

            MyLocationButton(

                modifier = Modifier.align(Alignment.BottomEnd)

            )

        }

    }

}