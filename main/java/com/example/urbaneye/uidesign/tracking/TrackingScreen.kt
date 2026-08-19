package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.urbaneye.viewmodel.TrackingViewModel
import com.example.urbaneye.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackingScreen(

    navController: NavController

) {

    val viewModel: TrackingViewModel = viewModel()

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text("My Complaints")

                },

                navigationIcon = {

                    IconButton(

                        onClick = {

                            navController.popBackStack()

                        }

                    ) {

                        Icon(

                            Icons.Default.ArrowBack,

                            contentDescription = null

                        )

                    }

                }

            )

        }

    ) { padding ->

        when {

            viewModel.isLoading -> {

                Box(

                    modifier = Modifier

                        .fillMaxSize()

                        .padding(padding),

                    contentAlignment = Alignment.Center

                ) {

                    CircularProgressIndicator()

                }

            }

            viewModel.complaints.isEmpty() -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {

                    EmptyTrackingState()

                }

            }

            else -> {

                LazyColumn(

                    modifier = Modifier

                        .fillMaxSize()

                        .padding(padding),

                    contentPadding = PaddingValues(16.dp),

                    verticalArrangement = Arrangement.spacedBy(16.dp)

                ) {

                    items(

                        viewModel.complaints

                    ) { complaint ->

                        ComplaintCard(

                            complaint = complaint,

                            onClick = {

                                navController.navigate(

                                    Screen.ComplaintDetails.createRoute(

                                        complaint.complaintId

                                    )

                                )

                            }

                        )

                    }

                }

            }

        }

    }

}