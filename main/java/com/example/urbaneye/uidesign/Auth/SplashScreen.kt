package com.example.urbaneye.uidesign.Auth

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.urbaneye.R
import com.example.urbaneye.navigation.Screen
import kotlinx.coroutines.delay
import com.google.firebase.auth.FirebaseAuth
@Composable
fun SplashScreen(
    navController: NavController
) {

    val logoScale = remember {
        Animatable(0.7f)
    }

    val alpha = remember {
        Animatable(0f)
    }

    LaunchedEffect(Unit) {

        logoScale.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 900,
                easing = FastOutSlowInEasing
            )
        )

        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(700)
        )

        delay(1200)

        val currentUser = FirebaseAuth.getInstance().currentUser

        if (currentUser != null) {

            navController.navigate(Screen.Permission.route) {

                popUpTo(Screen.Splash.route) {

                    inclusive = true

                }

            }

        } else {

            navController.navigate(Screen.Login.route) {

                popUpTo(Screen.Splash.route) {

                    inclusive = true

                }

            }

        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        Image(
            painter = painterResource(R.drawable.city),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            contentScale = ContentScale.FillWidth
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(R.drawable.urbaneye_logo),
                contentDescription = "UrbanEye Logo",
                modifier = Modifier
                    .size(220.dp)
                    .scale(logoScale.value)
                    .alpha(alpha.value)
            )
        }
    }
}