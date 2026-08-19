package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CitizenInfoCard(

    citizenName: String,

    currentDate: String

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(5.dp)

    ) {

        Column(

            modifier = Modifier.padding(18.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Icon(Icons.Default.Person, null)

                Spacer(Modifier.width(12.dp))

                Column {

                    Text("Citizen")

                    Text(

                        citizenName,

                        style = MaterialTheme.typography.titleMedium

                    )

                }

            }

            Divider()

            Row(verticalAlignment = Alignment.CenterVertically) {

                Icon(Icons.Default.CalendarMonth, null)

                Spacer(Modifier.width(12.dp))

                Column {

                    Text("Date")

                    Text(

                        currentDate,

                        style = MaterialTheme.typography.titleMedium

                    )

                }

            }

        }

    }

}