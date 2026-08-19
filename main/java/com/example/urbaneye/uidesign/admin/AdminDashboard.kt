package com.example.urbaneye.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.viewmodel.AdminDashboardViewModel

@Composable
fun AdminDashboard(

    viewModel: AdminDashboardViewModel = viewModel()

) {

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            AdminTopBar(

                admin = viewModel.admin

            )

        }

    ) { padding ->

        if (viewModel.loading) {

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = androidx.compose.ui.Alignment.Center

            ) {

                CircularProgressIndicator()

            }

        }

        else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),

                verticalArrangement = Arrangement.spacedBy(18.dp)

            ) {

                item {

                    AdminStatsCard(

                        pending = viewModel.pending,

                        assigned = viewModel.assigned,

                        resolved = viewModel.resolved

                    )

                }

                item {

                    Text(

                        text = "Recent Complaints",

                        style = MaterialTheme.typography.titleLarge,

                        fontWeight = FontWeight.Bold

                    )

                }

                items(

                    viewModel.complaints

                ) { complaint ->

                    AdminComplaintCard(

                        complaint = complaint

                    )

                }

            }

        }

    }

}
