package com.example.urbaneye.ui.tracking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.urbaneye.data.model.Complaint
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComplaintDetailsScreen(

    navController: NavController,

    complaintId: String

) {

    var complaint by remember {

        mutableStateOf<Complaint?>(null)

    }

    var loading by remember {

        mutableStateOf(true)

    }

    LaunchedEffect(Unit) {

        try {

            val document = FirebaseFirestore
                .getInstance()
                .collection("complaints")
                .document(complaintId)
                .get()
                .await()

            complaint =

                document.toObject(Complaint::class.java)

        }

        finally {

            loading = false

        }

    }

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text("Complaint Details")

                },

                navigationIcon = {

                    IconButton(

                        onClick = {

                            navController.popBackStack()

                        }

                    ) {

                        Icon(

                            Icons.Default.ArrowBack,

                            null

                        )

                    }

                }

            )

        }

    ) { padding ->

        when {

            loading -> {

                Box(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),

                    contentAlignment = androidx.compose.ui.Alignment.Center

                ) {

                    CircularProgressIndicator()

                }

            }

            complaint == null -> {

                Box(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),

                    contentAlignment = androidx.compose.ui.Alignment.Center

                ) {

                    Text(

                        "Complaint not found"

                    )

                }

            }

            else -> {

                val data = complaint!!

                val formattedDate =

                    SimpleDateFormat(

                        "dd MMM yyyy",

                        Locale.getDefault()

                    ).format(

                        Date(data.createdAt)

                    )

                val progress = when (data.status) {

                    "Pending" -> 0.20f

                    "Assigned" -> 0.45f

                    "In Progress" -> 0.75f

                    "Resolved" -> 1f

                    else -> 0f

                }

                val animatedProgress by animateFloatAsState(

                    targetValue = progress,

                    animationSpec = tween(900),

                    label = ""

                )

                Column(

                    modifier = Modifier

                        .fillMaxSize()

                        .padding(padding)

                        .verticalScroll(

                            rememberScrollState()

                        )

                        .padding(18.dp)

                ) {

                    AsyncImage(

                        model = data.imageUrl,

                        contentDescription = null,

                        modifier = Modifier

                            .fillMaxWidth()

                            .height(230.dp)

                            .clip(

                                RoundedCornerShape(24.dp)

                            )

                    )

                    Spacer(

                        modifier = Modifier.height(18.dp)

                    )

                    StatusChip(

                        data.status

                    )

                    Spacer(

                        modifier = Modifier.height(18.dp)

                    )

                    LinearProgressIndicator(

                        progress = {

                            animatedProgress

                        },

                        modifier = Modifier

                            .fillMaxWidth()

                            .height(8.dp)

                    )

                    Spacer(

                        modifier = Modifier.height(20.dp)

                    )

                    Text(

                        data.title,

                        style = MaterialTheme.typography.headlineSmall

                    )

                    Spacer(

                        modifier = Modifier.height(12.dp)

                    )

                    AssistChip(

                        onClick = { },

                        label = {

                            Text(

                                data.category

                            )

                        }

                    )

                    Spacer(

                        modifier = Modifier.height(18.dp)

                    )

                    Row(

                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically

                    ) {

                        Icon(

                            Icons.Default.CalendarToday,

                            null

                        )

                        Spacer(

                            modifier = Modifier.width(8.dp)

                        )

                        Text(

                            formattedDate

                        )

                    }

                    Spacer(

                        modifier = Modifier.height(12.dp)

                    )

                    Row(

                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically

                    ) {

                        Icon(

                            Icons.Default.LocationOn,

                            null

                        )

                        Spacer(

                            modifier = Modifier.width(8.dp)

                        )

                        Text(

                            data.address

                        )

                    }

                    Spacer(

                        modifier = Modifier.height(24.dp)

                    )
                    Card(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Column(

                            modifier = Modifier.padding(18.dp)

                        ) {

                            Text(

                                "Description",

                                style = MaterialTheme.typography.titleMedium

                            )

                            Spacer(

                                modifier = Modifier.height(10.dp)

                            )

                            Text(

                                data.description

                            )

                        }

                    }

                    Spacer(

                        modifier = Modifier.height(20.dp)

                    )

                    Card(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Column(

                            modifier = Modifier.padding(18.dp)

                        ) {

                            Text(

                                "Complaint ID",

                                style = MaterialTheme.typography.titleMedium

                            )

                            Spacer(

                                modifier = Modifier.height(8.dp)

                            )

                            Text(

                                data.complaintId,

                                style = MaterialTheme.typography.bodyMedium

                            )

                        }

                    }

                    Spacer(

                        modifier = Modifier.height(20.dp)

                    )

                    Card(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Column(

                            modifier = Modifier.padding(18.dp)

                        ) {

                            Text(

                                "Community Support",

                                style = MaterialTheme.typography.titleMedium

                            )

                            Spacer(

                                modifier = Modifier.height(10.dp)

                            )

                            Text(

                                "👍 ${data.supportCount} Citizens Supported"

                            )

                        }

                    }

                    Spacer(

                        modifier = Modifier.height(20.dp)

                    )

                    Card(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Column(

                            modifier = Modifier.padding(18.dp)

                        ) {

                            Text(

                                "Complaint Progress",

                                style = MaterialTheme.typography.titleMedium

                            )

                            Spacer(

                                modifier = Modifier.height(18.dp)

                            )

                            StatusTimeline(

                                currentStatus = data.status

                            )

                        }

                    }

                    Spacer(

                        modifier = Modifier.height(30.dp)

                    )

                }

            }

        }

        }

    }