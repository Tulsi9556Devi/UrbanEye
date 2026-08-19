package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun StatusChip(

    status: String

) {

    val color = when (status) {

        "Open" -> Color(0xFF2E7D32)

        "Assigned" -> Color(0xFF1565C0)

        "In Progress" -> Color(0xFFFF9800)

        "Resolved" -> Color(0xFF00897B)

        else -> Color.Gray

    }

    Row(

        modifier = Modifier

            .background(

                color.copy(alpha = 0.12f),

                RoundedCornerShape(50)

            )

            .padding(

                horizontal = 14.dp,

                vertical = 7.dp

            )

    ) {

        Text(

            text = status,

            color = color,

            style = MaterialTheme.typography.labelLarge,

            fontWeight = FontWeight.Bold

        )

    }

}