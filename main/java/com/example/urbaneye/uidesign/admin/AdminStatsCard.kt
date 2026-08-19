package com.example.urbaneye.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminStatsCard(

    pending: Int,

    assigned: Int,

    resolved: Int

) {

    Row(

        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement = Arrangement.spacedBy(12.dp)

    ) {

        StatusCard(

            modifier = Modifier.weight(1f),

            title = "Pending",

            value = pending,

            icon = Icons.Default.HourglassTop

        )

        StatusCard(

            modifier = Modifier.weight(1f),

            title = "Assigned",

            value = assigned,

            icon = Icons.Default.Assignment

        )

        StatusCard(

            modifier = Modifier.weight(1f),

            title = "Resolved",

            value = resolved,

            icon = Icons.Default.DoneAll

        )

    }

}