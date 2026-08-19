package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StatusTimeline(

    currentStatus: String

) {

    val steps = listOf(

        "Pending",

        "Assigned",

        "In Progress",

        "Resolved"

    )

    val currentIndex =

        steps.indexOf(currentStatus)

    Column {

        steps.forEachIndexed { index, status ->

            Row(

                verticalAlignment = Alignment.Top

            ) {

                Column(

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Box(

                        modifier = Modifier

                            .size(18.dp)

                            .background(

                                if (index <= currentIndex)

                                    MaterialTheme.colorScheme.primary

                                else

                                    Color.LightGray,

                                CircleShape

                            )

                    )

                    if (index != steps.lastIndex) {

                        Box(

                            modifier = Modifier

                                .width(3.dp)

                                .height(42.dp)

                                .background(

                                    if (index < currentIndex)

                                        MaterialTheme.colorScheme.primary

                                    else

                                        Color.LightGray

                                )

                        )

                    }

                }

                Spacer(

                    modifier = Modifier.width(14.dp)

                )

                Column {

                    Text(

                        status,

                        style = MaterialTheme.typography.titleSmall

                    )

                    Spacer(

                        modifier = Modifier.height(28.dp)

                    )

                }

            }

        }

    }

}