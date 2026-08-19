package com.example.urbaneye.uidesign.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Calendar
import androidx.compose.runtime.*
import androidx.compose.foundation.clickable
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Help
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeHeader(

    userName: String,

    onLogout: () -> Unit

) {

    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    var expanded by remember {

        mutableStateOf(false)

    }
    val firebaseUser = FirebaseAuth.getInstance().currentUser

    val email = firebaseUser?.email ?: ""
    val greeting = when {

        hour < 12 -> "Good Morning ☀️"

        hour < 17 -> "Good Afternoon 🌤"

        else -> "Good Evening 🌙"

    }

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )

    ) {

        Box(

            modifier = Modifier
                .background(

                    Brush.verticalGradient(

                        listOf(
                            Color(0xFF075A7E),
                            Color(0xFF0B6E99)
                        )

                    )

                )

        ) {

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp)

            ) {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Column(

                        modifier = Modifier.weight(1f)

                    ) {

                        Text(

                            text = greeting,

                            color = Color.White,

                            style = MaterialTheme.typography.titleMedium

                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(

                            text = userName,

                            style = MaterialTheme.typography.headlineSmall,

                            color = Color.White,

                            fontWeight = FontWeight.Bold

                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(

                            text = "Welcome back to UrbanEye",

                            color = Color.White.copy(alpha = .85f)

                        )

                    }

                    Surface(

                        modifier = Modifier.size(52.dp),

                        shape = CircleShape,

                        color = Color.White.copy(alpha = .20f)

                    ) {
                        Box {

                            Box(

                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .clickable {

                                        expanded = true

                                    },

                                contentAlignment = Alignment.Center

                            ) {

                                val initials = remember(userName) {

                                    userName
                                        .trim()
                                        .split(" ")
                                        .filter { it.isNotBlank() }
                                        .take(2)
                                        .joinToString("") {

                                            it.first().uppercase()

                                        }

                                }

                                Text(

                                    text = initials,

                                    style = MaterialTheme.typography.titleLarge,

                                    color = MaterialTheme.colorScheme.primary,

                                    fontWeight = FontWeight.Bold

                                )

                            }

                            DropdownMenu(

                                expanded = expanded,

                                onDismissRequest = {

                                    expanded = false

                                }

                            ) {

                                Text(

                                    text = userName,

                                    modifier = Modifier.padding(horizontal = 16.dp)

                                )

                                Text(

                                    text = email,

                                    modifier = Modifier.padding(horizontal = 16.dp),

                                    style = MaterialTheme.typography.bodySmall,

                                    color = MaterialTheme.colorScheme.onSurfaceVariant

                                )

                                HorizontalDivider()
                                DropdownMenuItem(

                                    text = {

                                        Text("My Profile")

                                    },

                                    leadingIcon = {

                                        Icon(Icons.Default.Person, null)

                                    },

                                    onClick = {

                                        expanded = false

                                    }

                                )
                                DropdownMenuItem(

                                    text = {

                                        Text("Settings")

                                    },

                                    leadingIcon = {

                                        Icon(Icons.Default.Settings, null)

                                    },

                                    onClick = {

                                        expanded = false

                                    }

                                )

                                DropdownMenuItem(

                                    text = {

                                        Text("Help & Feedback")

                                    },

                                    leadingIcon = {

                                        Icon(Icons.Default.Help, null)

                                    },

                                    onClick = {

                                        expanded = false

                                    }

                                )

                                DropdownMenuItem(

                                    text = {

                                        Text("About UrbanEye")

                                    },

                                    leadingIcon = {

                                        Icon(Icons.Default.Info, null)

                                    },

                                    onClick = {

                                        expanded = false

                                    }

                                )

                                HorizontalDivider()

                                DropdownMenuItem(

                                    text = {

                                        Text("Logout")

                                    },

                                    leadingIcon = {

                                        Icon(Icons.Default.Logout, null)

                                    },

                                    onClick = {

                                        expanded = false

                                        onLogout()

                                    }

                                )

                            }

                        }

                    }

                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(

                    text = "Let's make our city better 💙",

                    color = Color.White,

                    style = MaterialTheme.typography.titleMedium,

                    fontWeight = FontWeight.SemiBold

                )

            }

        }

    }

}
