package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height

@Composable
fun EmptyTrackingState() {

    Column(

        modifier = Modifier.fillMaxSize(),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center

    ) {

        Icon(

            imageVector = Icons.Outlined.Assignment,

            contentDescription = null

        )

        Spacer(

            modifier = Modifier.height(16.dp)

        )

        Text(

            text = "No Complaints Yet",

            style = MaterialTheme.typography.titleLarge

        )

        Spacer(

            modifier = Modifier.height(8.dp)

        )

        Text(

            text = "Your submitted complaints will appear here."

        )

    }

}