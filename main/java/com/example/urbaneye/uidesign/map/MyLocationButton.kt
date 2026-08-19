package com.example.urbaneye.ui.map

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MyLocationButton(

    modifier: Modifier = Modifier

) {

    FloatingActionButton(

        modifier = modifier.padding(

            end = 18.dp,
            bottom = 95.dp

        ),

        onClick = {

            /*
                Camera animation
                later.
             */

        }

    ) {

        Icon(

            imageVector = Icons.Default.MyLocation,

            contentDescription = null

        )

    }

}