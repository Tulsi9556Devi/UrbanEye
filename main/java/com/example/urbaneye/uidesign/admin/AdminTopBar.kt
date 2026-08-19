package com.example.urbaneye.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.urbaneye.data.model.Admin

@Composable
fun AdminTopBar(admin: Admin?) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 16.dp, top = 18.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { }) { Icon(Icons.Default.Menu, "Menu") }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("Good morning,", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(admin?.fullName ?: "Municipal Admin", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(admin?.department?.takeIf { it.isNotBlank() } ?: "Municipal Department", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        }
        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
            IconButton(onClick = { }) { Icon(Icons.Default.NotificationsNone, "Notifications", tint = MaterialTheme.colorScheme.primary) }
        }
    }
}
