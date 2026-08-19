package com.example.urbaneye.uidesign.complaint

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController

@Composable
fun CameraScreen(

    navController: NavController,

    onImageCaptured: (Bitmap) -> Unit

) {

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val cameraController = remember {
        CameraController(context)
    }

    var hasPermission by remember {

        mutableStateOf(

            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED

        )

    }

    val launcher = rememberLauncherForActivityResult(

        ActivityResultContracts.RequestPermission()

    ) {

        hasPermission = it

    }

    LaunchedEffect(Unit) {

        if (!hasPermission) {

            launcher.launch(Manifest.permission.CAMERA)

        }

    }

    if (!hasPermission) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            CircularProgressIndicator()

        }

        return

    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        AndroidView(

            modifier = Modifier.fillMaxSize(),

            factory = {

                PreviewView(it).apply {

                    scaleType = PreviewView.ScaleType.FILL_CENTER

                    controller = cameraController.controller

                    cameraController.controller.bindToLifecycle(
                        lifecycleOwner
                    )

                }

            }

        )

        IconButton(

            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp),

            onClick = {

                navController.popBackStack()

            }

        ) {

            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color.White
            )

        }

        FloatingActionButton(

            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp),

            shape = CircleShape,

            containerColor = MaterialTheme.colorScheme.primary,

            onClick = {

                /*
                 Next step:
                 cameraController.captureImage(...)
                 */

            }

        ) {

            Icon(

                imageVector = Icons.Default.CameraAlt,

                contentDescription = null

            )

        }

    }

}