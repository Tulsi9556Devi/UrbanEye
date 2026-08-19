package com.example.urbaneye.uidesign.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.example.urbaneye.utils.FileUtils

object CameraCapture {

    lateinit var imageCapture: ImageCapture

    fun startCamera(

        context: Context,

        lifecycleOwner: LifecycleOwner,

        previewView: PreviewView

    ) {

        val cameraProviderFuture =

            ProcessCameraProvider.getInstance(context)

        cameraProviderFuture.addListener({

            val cameraProvider =

                cameraProviderFuture.get()

            val preview =

                Preview.Builder().build()

            preview.setSurfaceProvider(

                previewView.surfaceProvider

            )

            imageCapture =

                ImageCapture.Builder()

                    .setCaptureMode(

                        ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY

                    )

                    .build()

            val cameraSelector =

                CameraSelector.DEFAULT_BACK_CAMERA

            cameraProvider.unbindAll()

            cameraProvider.bindToLifecycle(

                lifecycleOwner,

                cameraSelector,

                preview,

                imageCapture

            )

        }, ContextCompat.getMainExecutor(context))

    }

    fun captureImage(

        context: Context,

        onImageCaptured: (String) -> Unit,

        onError: (Exception) -> Unit

    ) {

        val file = FileUtils.createImageFile(context)

        val outputOptions =

            ImageCapture.OutputFileOptions.Builder(file)

                .build()

        imageCapture.takePicture(

            outputOptions,

            ContextCompat.getMainExecutor(context),

            object : ImageCapture.OnImageSavedCallback {

                override fun onImageSaved(

                    outputFileResults: ImageCapture.OutputFileResults

                ) {

                    onImageCaptured(file.absolutePath)

                }

                override fun onError(

                    exception: ImageCaptureException

                ) {

                    onError(exception)

                }

            }

        )

    }

}