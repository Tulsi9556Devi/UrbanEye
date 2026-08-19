package com.example.urbaneye.data.model

import android.graphics.Bitmap

data class CameraResult(

    val bitmap: Bitmap,

    val latitude: Double,

    val longitude: Double,

    val address: String,

    val timeStamp: Long = System.currentTimeMillis()

)