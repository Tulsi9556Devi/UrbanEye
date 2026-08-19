package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun LocationCard(

    location: String,

    isLoading: Boolean

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            Box(

                modifier = Modifier
                    .size(52.dp)
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = .12f),
                        RoundedCornerShape(16.dp)
                    ),

                contentAlignment = Alignment.Center

            ) {

                Icon(

                    imageVector = Icons.Default.LocationOn,

                    contentDescription = null,

                    tint = MaterialTheme.colorScheme.primary

                )

            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(

                    text = "Current Location",

                    fontWeight = FontWeight.Bold

                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(

                    text = if (isLoading)
                        "Fetching location..."
                    else
                        location,

                    color = Color.Gray,

                    style = MaterialTheme.typography.bodyMedium

                )

            }

        }

    }

}