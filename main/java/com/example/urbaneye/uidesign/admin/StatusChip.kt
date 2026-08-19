package com.example.urbaneye.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier

@Composable
fun StatusChip(

    status: String

) {

    val background = when (status) {

        "Pending" -> Color(0xFFFFF3CD)

        "Assigned" -> Color(0xFFD6ECFF)

        "In Progress" -> Color(0xFFFFE0B2)

        "Resolved" -> Color(0xFFD4EDDA)

        else -> Color.LightGray

    }

    val textColor = when (status) {

        "Pending" -> Color(0xFF856404)

        "Assigned" -> Color(0xFF0D6EFD)

        "In Progress" -> Color(0xFFEF6C00)

        "Resolved" -> Color(0xFF2E7D32)

        else -> Color.DarkGray

    }

    Surface(

        shape = RoundedCornerShape(50.dp),

        color = background

    ) {

        Text(

            text = status,

            modifier = Modifier
                .padding(
                    horizontal = 14.dp,
                    vertical = 7.dp
                ),

            color = textColor,

            style = MaterialTheme.typography.labelLarge,

            fontWeight = FontWeight.Bold

        )

    }

}