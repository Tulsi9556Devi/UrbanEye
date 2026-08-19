package com.example.urbaneye.uidesign.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.R
import com.example.urbaneye.viewmodel.DashboardViewModel
import com.example.urbaneye.navigation.Screen
import com.google.firebase.auth.FirebaseAuth

data class DashboardItem(
    val title: String,
    val subtitle: String,
    val image: Int,
    val route: String
)

@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit
) {

    val viewModel: DashboardViewModel = viewModel()
    val user by viewModel.user.collectAsState()

    val dashboardItems = listOf(

        DashboardItem(
            "Register Complaint",
            "Report civic issues",
            R.drawable.complaint,
            "complaint"
        ),

        DashboardItem(
            "Track Complaint",
            "Check complaint status",
            R.drawable.track,
            "tracking"
        ),

        DashboardItem(
            "Smart City Map",
            "Nearby complaints",
            R.drawable.map,
            "map"
        ),

        DashboardItem(
            "Community Support",
            "Support nearby complaints",
            R.drawable.support,
            "support"
        )
    )

    Scaffold(

        bottomBar = {

            BottomNavBar(
                onNavigate = onNavigate
            )

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),

            contentPadding = PaddingValues(
                top = 18.dp,
                bottom = 24.dp
            ),

            verticalArrangement = Arrangement.spacedBy(22.dp)

        ) {

            item {

                HomeHeader(

                    userName = user?.fullName ?: "UrbanEye User",

                    onLogout = {

                        FirebaseAuth.getInstance().signOut()

                        onNavigate(Screen.Login.route)

                    }

                )

            }

            item {

                Text(

                    text = "Quick Actions",

                    style = MaterialTheme.typography.titleLarge

                )

            }

            item {

                LazyVerticalGrid(

                    columns = GridCells.Fixed(2),

                    modifier = Modifier.height(360.dp),

                    horizontalArrangement = Arrangement.spacedBy(16.dp),

                    verticalArrangement = Arrangement.spacedBy(16.dp),

                    userScrollEnabled = false

                ) {

                    items(dashboardItems) { item ->

                        QuickActionCard(

                            title = item.title,

                            subtitle = item.subtitle,

                            image = item.image

                        ) {

                            onNavigate(item.route)
                            }

                        }

                    }

                }

            }


    }

}