package com.example.urbaneye.uidesign.Auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.urbaneye.uidesign.components.GoogleButton
import com.example.urbaneye.uidesign.components.PasswordField
import com.example.urbaneye.uidesign.components.UrbanEyeButton
import com.example.urbaneye.uidesign.components.UrbanEyeTextField
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.urbaneye.viewmodel.AuthViewModel
import com.example.urbaneye.navigation.Screen
import com.example.urbaneye.data.remote.FirestoreService

@Composable
fun LoginForm(
    navController: NavController,
    onSignupClick: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val viewModel: AuthViewModel = viewModel()
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {

        Text(
            text = "Email",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        UrbanEyeTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = "Enter Email",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Password",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        PasswordField(
            value = password,
            onValueChange = {
                password = it
            },
            label = "Enter Password"
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Forgot Password?",
            modifier = Modifier
                .align(Alignment.End)
                .clickable {

                    // TODO Later

                },
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(24.dp))

        UrbanEyeButton(
            text = "Login",
            modifier = Modifier.fillMaxWidth()
        ) {

            if(email.isBlank()){

                Toast.makeText(
                    context,
                    "Enter Email",
                    Toast.LENGTH_SHORT
                ).show()

            }
            else if(password.isBlank()){

                Toast.makeText(
                    context,
                    "Enter Password",
                    Toast.LENGTH_SHORT
                ).show()

            }
            else{

                viewModel.login(
                    email,
                    password
                )

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        GoogleButton {

            // Google Sign In

        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Don't have an account? "
            )

            Text(
                text = "Sign Up",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {

                    onSignupClick()

                }
            )

        }

    }
    LaunchedEffect(viewModel.authSuccess){

        if(viewModel.authSuccess){

            val firestoreService = FirestoreService()

            val role = firestoreService.getUserRole()


            if(role == "admin"){

                navController.navigate(
                    Screen.AdminDashboard.route
                )

            }
            else{

                navController.navigate(
                    Screen.Dashboard.route
                )

            }

        }

    }
    LaunchedEffect(viewModel.errorMessage) {

        viewModel.errorMessage?.let {

            Toast.makeText(
                context,
                it,
                Toast.LENGTH_LONG
            ).show()

        }

    }
}