package com.example.urbaneye.uidesign.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
fun TopWave() {

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {

        val path = Path()

        path.moveTo(0f, 0f)

        path.lineTo(size.width, 0f)

        path.lineTo(size.width, size.height * 0.82f)

        path.quadraticBezierTo(
            size.width * 0.72f,
            size.height * 0.42f,
            size.width * 0.25f,
            size.height * 0.78f
        )

        path.quadraticBezierTo(
            size.width * 0.08f,
            size.height * 0.90f,
            0f,
            size.height * 0.80f
        )

        path.close()

        drawPath(
            path = path,
            color = Color(0xFFA7F1ED)
        )
    }

}