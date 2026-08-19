package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ReadOnlyField(

    label: String,

    value: String

) {

    OutlinedTextField(

        value = value,

        onValueChange = {},

        readOnly = true,

        modifier = Modifier.fillMaxWidth(),

        label = {

            Text(label)

        },

        textStyle = MaterialTheme.typography.bodyLarge

    )

}