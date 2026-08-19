package com.example.urbaneye.uidesign.dashboard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun QuickActionCard(

    title: String,

    subtitle: String,

    image: Int,

    onClick: () -> Unit

) {

    val interactionSource = remember { MutableInteractionSource() }

    val pressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(

        if (pressed) 0.96f else 1f,

        label = ""

    )

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .height(174.dp)
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp,
            pressedElevation = 3.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 16.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.SpaceBetween

        ) {

            Image(

                painter = painterResource(image),

                contentDescription = null,

                modifier = Modifier
                    .size(78.dp),

                contentScale = ContentScale.Fit

            )

            Column(

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(

                    text = title,

                    style = MaterialTheme.typography.titleMedium,

                    fontWeight = FontWeight.Bold,
                    maxLines = 1

                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(

                    text = subtitle,

                    style = MaterialTheme.typography.bodySmall,

                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2

                )

            }

        }

    }

}
