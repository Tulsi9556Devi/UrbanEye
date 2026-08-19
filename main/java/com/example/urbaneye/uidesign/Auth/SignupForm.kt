package com.example.urbaneye.uidesign.Auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.urbaneye.uidesign.components.PasswordField
import com.example.urbaneye.uidesign.components.UrbanEyeButton
import com.example.urbaneye.uidesign.components.UrbanEyeTextField
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.example.urbaneye.viewmodel.AuthViewModel
import com.example.urbaneye.navigation.Screen

@Composable
fun SignupForm(
    navController: NavController,
    onLoginClick: () -> Unit
) {

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val viewModel: AuthViewModel = viewModel()
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {

        Text(
            text = "Full Name",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        UrbanEyeTextField(
            value = fullName,
            onValueChange = {
                fullName = it
            },
            label = "Enter Full Name",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(18.dp))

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

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Confirm Password",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        PasswordField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
            },
            label = "Confirm Password"
        )

        Spacer(modifier = Modifier.height(28.dp))

        UrbanEyeButton(
            text = "Create Account",
            modifier = Modifier.fillMaxWidth()
        ) {

            when{

                fullName.isBlank()->{

                    Toast.makeText(
                        context,
                        "Enter Name",
                        Toast.LENGTH_SHORT
                    ).show()

                }

                email.isBlank()->{

                    Toast.makeText(
                        context,
                        "Enter Email",
                        Toast.LENGTH_SHORT
                    ).show()

                }

                password.length<6->{

                    Toast.makeText(
                        context,
                        "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT
                    ).show()

                }

                password!=confirmPassword->{

                    Toast.makeText(
                        context,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else->{

                    viewModel.signup(
                        fullName,
                        email,
                        password
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Already have an account? "
            )

            Text(
                text = "Login",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {

                    onLoginClick()

                }
            )

        }

    }
    LaunchedEffect(viewModel.authSuccess){

        if(viewModel.authSuccess){

            navController.navigate(Screen.Dashboard.route) {

                popUpTo(Screen.Login.route) {
                    inclusive = true
                }

            }

            viewModel.clearState()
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
