package com.example.urbaneye.uidesign.complaint

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CategorySection(

    selectedCategory: String,

    onCategorySelected: (String) -> Unit

) {

    val categories = listOf(

        "Garbage",

        "Pothole",

        "Street Light",

        "Drainage",

        "Water Leakage",

        "Road Damage",

        "Others"

    )

    Column {

        Text(

            text = "Complaint Category",

            style = MaterialTheme.typography.titleMedium

        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(

            horizontalArrangement = Arrangement.spacedBy(10.dp)

        ) {

            items(categories) { category ->

                AssistChip(

                    onClick = {

                        onCategorySelected(category)

                    },

                    label = {

                        Text(category)

                    },

                    colors = AssistChipDefaults.assistChipColors(

                        containerColor =
                            if (selectedCategory == category)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.surfaceVariant,

                        labelColor =
                            if (selectedCategory == category)
                                MaterialTheme.colorScheme.onPrimary
                            else
                                MaterialTheme.colorScheme.onSurface

                    )

                )

            }

        }

    }

}