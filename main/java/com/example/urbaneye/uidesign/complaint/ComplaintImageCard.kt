package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import android.graphics.Bitmap

@Composable
fun ComplaintImageCard(

    image: Bitmap?,

    onCameraClick: () -> Unit

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )

    ) {

        Column(

            modifier = Modifier.padding(18.dp)

        ) {

            Text(

                text = "Complaint Photo",

                style = MaterialTheme.typography.titleMedium

            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFF5F7FA))
                    .clickable {

                        onCameraClick()

                    },

                contentAlignment = Alignment.Center

            ) {

                if (image == null) {

                    Column(

                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {

                        Icon(

                            imageVector = Icons.Default.CameraAlt,

                            contentDescription = null,

                            tint = MaterialTheme.colorScheme.primary,

                            modifier = Modifier.size(52.dp)

                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(

                            text = "Tap to Capture Image"

                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(

                            text = "Only photos taken from UrbanEye are accepted",

                            style = MaterialTheme.typography.bodySmall,

                            color = Color.Gray

                        )

                    }

                } else {

                    Image(

                        bitmap = image.asImageBitmap(),

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop

                    )

                }

            }

        }

    }

}