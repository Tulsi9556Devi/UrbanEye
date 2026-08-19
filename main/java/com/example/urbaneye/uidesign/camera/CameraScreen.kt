package com.example.urbaneye.uidesign.camera

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import androidx.camera.view.PreviewView

@Composable
fun CameraScreen(

    navController: NavController

) {

    val context = LocalContext.current

    val lifecycleOwner = LocalLifecycleOwner.current

    val previewView = remember {

        PreviewView(context)

    }

    LaunchedEffect(Unit) {

        CameraCapture.startCamera(

            context = context,

            lifecycleOwner = lifecycleOwner,

            previewView = previewView

        )

    }

    Box(

        modifier = Modifier.fillMaxSize()

    ) {

        CameraPreview(

            previewView = previewView,

            modifier = Modifier.fillMaxSize()

        )

        FloatingActionButton(

            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .size(72.dp),

            shape = CircleShape,

            onClick = {

                CameraCapture.captureImage(

                    context = context,

                    onImageCaptured = { path ->

                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("capturedImage", path)

                        navController.popBackStack()

                    },

                    onError = {

                    }

                )

            }

        ) {

            Icon(

                imageVector = Icons.Default.CameraAlt,

                contentDescription = null

            )

        }

    }

}