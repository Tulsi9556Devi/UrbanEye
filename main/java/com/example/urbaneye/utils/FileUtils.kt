package com.example.urbaneye.utils

import android.content.Context
import java.io.File

object FileUtils {

    fun createImageFile(

        context: Context

    ): File {

        return File(

            context.cacheDir,

            "UrbanEye_${System.currentTimeMillis()}.jpg"

        )

    }

}