package com.example.urbaneye.ui.map

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MapTopBar(

    modifier: Modifier = Modifier

) {

    var search by remember {

        mutableStateOf("")

    }

    Card(

        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),

        elevation = CardDefaults.cardElevation(8.dp)

    ) {

        OutlinedTextField(

            value = search,

            onValueChange = {

                search = it

            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {

                Text("Search complaints")

            },

            leadingIcon = {

                Icon(

                    imageVector = Icons.Default.Search,

                    contentDescription = null

                )

            },

            colors = OutlinedTextFieldDefaults.colors()

        )

    }

}