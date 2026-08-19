package com.example.urbaneye.uidesign.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AuthSegment(
    isLogin: Boolean,
    onLoginClick: () -> Unit,
    onSignupClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                RoundedCornerShape(16.dp)
            )
            .padding(4.dp)
    ) {

        val loginColor by animateColorAsState(
            if (isLogin)
                MaterialTheme.colorScheme.primary
            else
                Color.Transparent,
            label = ""
        )

        val signupColor by animateColorAsState(
            if (!isLogin)
                MaterialTheme.colorScheme.primary
            else
                Color.Transparent,
            label = ""
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .background(
                    loginColor,
                    RoundedCornerShape(12.dp)
                )
                .clickable { onLoginClick() }
                .padding(vertical = 13.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                "Login",
                color = if (isLogin) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelLarge
            )

        }

        Box(
            modifier = Modifier
                .weight(1f)
                .background(
                    signupColor,
                    RoundedCornerShape(12.dp)
                )
                .clickable { onSignupClick() }
                .padding(vertical = 13.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                "Sign Up",
                color = if (!isLogin) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelLarge
            )

        }

    }

}
