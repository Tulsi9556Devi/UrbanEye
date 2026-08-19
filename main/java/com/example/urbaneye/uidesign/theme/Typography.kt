package com.example.urbaneye.uidesign.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.urbaneye.R

val InriaSerif = FontFamily(

    Font(
        R.font.inria_serif_regular,
        FontWeight.Normal
    ),

    Font(
        R.font.inria_serif_bold,
        FontWeight.Bold
    )

)

val UrbanEyeTypography = Typography(

    headlineLarge = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 43.sp
    ),

    headlineMedium = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 29.sp,
        lineHeight = 35.sp
    ),

    titleLarge = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 23.sp,
        lineHeight = 29.sp
    ),

    titleMedium = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 25.sp
    ),

    bodyMedium = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),

    labelLarge = TextStyle(
        fontFamily = InriaSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)
