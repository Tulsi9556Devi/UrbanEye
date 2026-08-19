package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.urbaneye.data.model.Complaint
import androidx.compose.runtime.remember
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue

@Composable
fun ComplaintCard(

    complaint: Complaint,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(8.dp)

    ) {

        Column(

            modifier = Modifier.padding(18.dp)

        ) {

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceBetween,

                verticalAlignment = Alignment.CenterVertically

            ) {

                StatusChip(

                    complaint.status

                )

                Row(

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Icon(

                        Icons.Default.CalendarToday,

                        null,

                        modifier = Modifier.size(16.dp),

                        tint = Color.Gray

                    )

                    Spacer(

                        modifier = Modifier.width(4.dp)

                    )
                    val formattedDate = remember(complaint.createdAt) {

                        java.text.SimpleDateFormat(
                            "dd MMM yyyy",
                            java.util.Locale.getDefault()
                        ).format(
                            java.util.Date(complaint.createdAt)
                        )

                    }
                    Text(
                        formattedDate,
                        color = Color.Gray,
                        style = MaterialTheme.typography.labelMedium
                    )

                }

            }

            Spacer(modifier = Modifier.height(16.dp))

            Row {

                AsyncImage(

                    model = complaint.imageUrl,

                    contentDescription = null,

                    modifier = Modifier

                        .size(90.dp)

                        .clip(

                            RoundedCornerShape(18.dp)

                        )

                )

                Spacer(

                    modifier = Modifier.width(16.dp)

                )

                Column(

                    modifier = Modifier.weight(1f)

                ) {

                    Text(

                        complaint.title,

                        style = MaterialTheme.typography.titleMedium,

                        fontWeight = FontWeight.Bold

                    )

                    Spacer(

                        modifier = Modifier.height(6.dp)

                    )

                    Text(

                        complaint.description,

                        maxLines = 2,

                        overflow = TextOverflow.Ellipsis,

                        color = Color.Gray

                    )

                }

            }

            Spacer(

                modifier = Modifier.height(18.dp)

            )

            val progress = when (complaint.status) {

                "Pending" -> 0.20f

                "Assigned" -> 0.45f

                "In Progress" -> 0.75f

                "Resolved" -> 1f

                else -> 0f

            }

            val animatedProgress by animateFloatAsState(

                targetValue = progress,

                animationSpec = tween(900),

                label = ""

            )

            LinearProgressIndicator(

                progress = { animatedProgress },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape)

            )
            Spacer(

                modifier = Modifier.height(18.dp)

            )

            Row(

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    Icons.Default.LocationOn,

                    null,

                    tint = MaterialTheme.colorScheme.primary

                )

                Spacer(

                    modifier = Modifier.width(6.dp)

                )

                Text(

                    complaint.address,

                    maxLines = 1,

                    overflow = TextOverflow.Ellipsis

                )

            }

            Spacer(

                modifier = Modifier.height(16.dp)

            )

            HorizontalDivider()

            Spacer(

                modifier = Modifier.height(14.dp)

            )

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceBetween,

                verticalAlignment = Alignment.CenterVertically

            ) {

                Surface(

                    color = MaterialTheme.colorScheme.primaryContainer,

                    shape = RoundedCornerShape(50)

                ) {

                    Text(

                        text = complaint.category,

                        modifier = Modifier.padding(

                            horizontal = 14.dp,

                            vertical = 8.dp

                        )

                    )

                }

                Row(

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Icon(

                        Icons.Default.ThumbUp,

                        null

                    )

                    Spacer(

                        modifier = Modifier.width(5.dp)

                    )

                    Text(

                        "${complaint.supportCount}"

                    )

                }

            }

        }

    }

}