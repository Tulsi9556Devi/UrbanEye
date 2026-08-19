package com.example.urbaneye.uidesign.dashboard

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import com.example.urbaneye.navigation.Screen

@Composable
fun BottomNavBar(

    onNavigate: (String) -> Unit

) {

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 4.dp
    ) {

        NavigationBarItem(

            selected = true,

            onClick = {

                onNavigate(Screen.Dashboard.route)

            },

            icon = {

                Icon(Icons.Default.Home, null)

            },

            label = {

                Text("Home")

            }

        )

        NavigationBarItem(

            selected = false,

            onClick = {

                onNavigate(Screen.Map.route)

            },

            icon = {

                Icon(Icons.Default.Map, null)

            },

            label = {

                Text("Map")

            }

        )

        NavigationBarItem(

            selected = false,

            onClick = {

                onNavigate(Screen.Support.route)

            },

            icon = {

                Icon(Icons.Default.Notifications, null)

            },

            label = {

                Text("Alerts")

            }

        )

        NavigationBarItem(

            selected = false,

            onClick = {

                onNavigate(Screen.AI.route)

            },

            icon = {

                Icon(Icons.Default.SmartToy, null)

            },

            label = {

                Text("AI")

            }

        )

    }

}
