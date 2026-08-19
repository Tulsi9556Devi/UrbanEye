package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DescriptionSection(

    description: String,

    onDescriptionChange: (String) -> Unit

) {

    Column {

        Text(

            text = "Description",

            style = MaterialTheme.typography.titleMedium

        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(

            value = description,

            onValueChange = onDescriptionChange,

            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),

            placeholder = {

                Text(
                    "Describe the issue..."
                )

            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = MaterialTheme.colorScheme.primary,

                unfocusedBorderColor = MaterialTheme.colorScheme.outline

            )

        )

    }

}