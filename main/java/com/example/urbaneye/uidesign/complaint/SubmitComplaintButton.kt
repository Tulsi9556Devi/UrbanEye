package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SubmitComplaintButton(

    loading: Boolean,

    onClick: () -> Unit

) {

    Button(

        onClick = onClick,

        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp),

        shape = RoundedCornerShape(18.dp),

        colors = ButtonDefaults.buttonColors(

            containerColor = MaterialTheme.colorScheme.primary

        )

    ) {

        if (loading) {

            CircularProgressIndicator(

                modifier = Modifier.height(24.dp),

                color = Color.White,

                strokeWidth = 2.dp

            )

        } else {

            Icon(

                imageVector = Icons.Default.Send,

                contentDescription = null

            )

            Text(

                text = "  Submit Complaint"

            )

        }

    }

}