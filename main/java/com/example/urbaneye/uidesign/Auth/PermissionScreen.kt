package com.example.urbaneye.uidesign.Auth

import android.Manifest
import android.content.Intent
import android.location.LocationManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.urbaneye.navigation.Screen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun PermissionScreen(

    navController: NavController

) {

    val context = LocalContext.current

    var locationGranted by remember {

        mutableStateOf(false)

    }

    var cameraGranted by remember {

        mutableStateOf(false)

    }

    val locationLauncher = rememberLauncherForActivityResult(

        ActivityResultContracts.RequestPermission()

    ) {

        locationGranted = it

    }

    val cameraLauncher = rememberLauncherForActivityResult(

        ActivityResultContracts.RequestPermission()

    ) {

        cameraGranted = it

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center

    ) {

        Card(

            elevation = CardDefaults.cardElevation(6.dp)

        ) {

            Column(

                modifier = Modifier.padding(20.dp),

                verticalArrangement = Arrangement.spacedBy(20.dp)

            ) {

                Text(

                    "UrbanEye Permissions",

                    style = MaterialTheme.typography.headlineSmall

                )

                Button(

                    onClick = {

                        locationLauncher.launch(

                            Manifest.permission.ACCESS_FINE_LOCATION

                        )

                    }

                ) {

                    Text("Allow Location")

                }

                Button(

                    onClick = {

                        cameraLauncher.launch(

                            Manifest.permission.CAMERA

                        )

                    }

                ) {

                    Text("Allow Camera")

                }

                Button(

                    onClick = {

                        val manager = context.getSystemService(

                            LocationManager::class.java

                        )

                        val enabled = manager.isProviderEnabled(

                            LocationManager.GPS_PROVIDER

                        )

                        if (!enabled) {

                            context.startActivity(

                                Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)

                            )

                            return@Button

                        }

                        val currentUser = FirebaseAuth.getInstance().currentUser

                        if (currentUser == null) {

                            navController.navigate(Screen.Login.route) {

                                popUpTo(Screen.Permission.route) {

                                    inclusive = true

                                }

                            }

                        } else {

                            navController.navigate(Screen.Dashboard.route) {

                                popUpTo(Screen.Permission.route) {

                                    inclusive = true

                                }

                            }

                        }

                    },

                    enabled = locationGranted && cameraGranted

                ) {

                    Text("Continue")

                }

            }

        }

    }

}