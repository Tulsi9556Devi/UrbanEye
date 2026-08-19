package com.example.urbaneye.uidesign.complaint

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView

class CameraController(
    private val context: Context
) {

    val controller = LifecycleCameraController(context).apply {

        cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

        setEnabledUseCases(

            LifecycleCameraController.IMAGE_CAPTURE

        )

    }

    fun bind(previewView: PreviewView) {

        previewView.controller = controller

    }

}