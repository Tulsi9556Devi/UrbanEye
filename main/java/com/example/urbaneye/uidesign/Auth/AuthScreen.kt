package com.example.urbaneye.uidesign.Auth

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.urbaneye.R
import com.example.urbaneye.uidesign.components.AuthSegment
import com.example.urbaneye.uidesign.theme.TopWave

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AuthScreen(
    navController: NavController
) {

    var isLogin by remember {
        mutableStateOf(true)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Box {

                TopWave()

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 55.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Welcome to",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF34495E)
                    )

                    Text(
                        text = "UrbanEye",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color(color = 0xFF34495E)
                    )

                    Text(
                        text = "Smart Public Complaint Portal",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Image(
                        painter = painterResource(R.drawable.citizens1),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth(0.72f),
                        contentScale = ContentScale.Fit
                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            AuthSegment(
                isLogin = isLogin,
                onLoginClick = {
                    isLogin = true
                },
                onSignupClick = {
                    isLogin = false
                }
            )

            Spacer(modifier = Modifier.height(22.dp))

            AnimatedContent(
                targetState = isLogin,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "Auth Animation"
            ) { login ->

                if (login) {

                    LoginForm(
                        navController = navController,
                        onSignupClick = {
                            isLogin = false
                        }
                    )

                } else {

                    SignupForm(
                        navController = navController,
                        onLoginClick = {
                            isLogin = true
                        }
                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.BottomCenter
            ) {

                Image(
                    painter = painterResource(R.drawable.city),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillWidth
                )

                Image(
                    painter = painterResource(R.drawable.citizen2),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth(.90f)
                        .padding(bottom = 4.dp),
                    contentScale = ContentScale.FillWidth
                )

            }

        }

    }

}