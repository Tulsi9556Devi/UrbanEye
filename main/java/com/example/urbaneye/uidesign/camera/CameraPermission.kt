package com.example.urbaneye.uidesign.camera

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*

@Composable
fun CameraPermission(

    onPermissionGranted: () -> Unit

) {

    var granted by remember {

        mutableStateOf(false)

    }

    val launcher = rememberLauncherForActivityResult(

        ActivityResultContracts.RequestPermission()

    ) { isGranted ->

        granted = isGranted

    }

    LaunchedEffect(Unit) {

        launcher.launch(

            Manifest.permission.CAMERA

        )

    }

    if (granted) {

        onPermissionGranted()

    }

}