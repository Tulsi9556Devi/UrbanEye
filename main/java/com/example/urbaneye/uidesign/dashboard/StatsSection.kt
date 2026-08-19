package com.example.urbaneye.uidesign.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun StatsSection() {

    Column {

        Text(
            text = "Complaint Statistics",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            StatCard(
                modifier = Modifier.weight(1f),
                title = "Pending",
                value = "0"
            )

            StatCard(
                modifier = Modifier.weight(1f),
                title = "Resolved",
                value = "0"
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        StatCard(
            modifier = Modifier.fillMaxWidth(),
            title = "Total Complaints",
            value = "0"
        )

    }

}

@Composable
private fun StatCard(

    modifier: Modifier,

    title: String,

    value: String

) {

    Card(

        modifier = modifier,

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(5.dp)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title
            )

        }

    }

}