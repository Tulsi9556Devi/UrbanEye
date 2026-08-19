package com.example.urbaneye.ui.map

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.urbaneye.data.model.MapMode

@Composable
fun MapModeToggle(

    modifier: Modifier = Modifier,

    currentMode: MapMode,

    onModeChanged: (MapMode) -> Unit

) {

    Surface(

        modifier = modifier.padding(

            bottom = 25.dp

        ),

        shape = RoundedCornerShape(50.dp),

        shadowElevation = 8.dp

    ) {

        Row(

            horizontalArrangement = Arrangement.spacedBy(10.dp),

            modifier = Modifier.padding(8.dp)

        ) {

            FilterChip(

                selected = currentMode == MapMode.PINS,

                onClick = {

                    onModeChanged(MapMode.PINS)

                },

                label = {

                    Text("📍 Pins")

                },

                colors = FilterChipDefaults.filterChipColors()

            )

            FilterChip(

                selected = currentMode == MapMode.HEATMAP,

                onClick = {

                    onModeChanged(MapMode.HEATMAP)

                },

                label = {

                    Text("🔥 Heat")

                },

                colors = FilterChipDefaults.filterChipColors()

            )

        }

    }

}