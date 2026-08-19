package com.example.urbaneye.ui.support

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.viewmodel.SupportViewModel

@Composable
fun SupportScreen(viewModel: SupportViewModel = viewModel()) {
    val context = LocalContext.current
    val complaints = viewModel.complaints
    var search by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Latest") }
    var selectedComplaintId by remember { mutableStateOf<String?>(null) }

    val filteredComplaints = remember(complaints, search, selectedFilter) {
        var list = complaints
        if (search.isNotBlank()) {
            list = list.filter {
                it.title.contains(search, true) || it.description.contains(search, true) ||
                    it.address.contains(search, true)
            }
        }
        when (selectedFilter) {
            "Latest" -> list.sortedByDescending { it.createdAt }
            "Most Supported" -> list.sortedByDescending { viewModel.supportCounts[it.complaintId] ?: 0 }
            else -> list
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF075A7E), Color(0xFF0B6E99)))
                    )
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Support", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text("Support your community. Make a difference.", color = Color.White.copy(alpha = .88f), style = MaterialTheme.typography.bodyMedium)
                    }
                    Row {
                        IconButton(onClick = { }) { Icon(Icons.Default.Search, "Search", tint = Color.White) }
                        IconButton(onClick = { }) { Icon(Icons.Default.Tune, "Filters", tint = Color.White) }
                    }
                }
                Spacer(Modifier.height(18.dp))
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.primary) },
                    placeholder = { Text("Search complaints") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    )
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = selectedFilter == "Latest", onClick = { selectedFilter = "Latest" }, label = { Text("Latest") })
                    FilterChip(selected = selectedFilter == "Most Supported", onClick = { selectedFilter = "Most Supported" }, label = { Text("Most supported") })
                }
            }
        }
    ) { padding ->
        if (filteredComplaints.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No complaints available.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                state = rememberLazyListState(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredComplaints, key = { it.complaintId }) { complaint ->
                    LaunchedEffect(complaint.complaintId) { viewModel.refreshSupport(complaint.complaintId) }
                    SupportCard(
                        complaint = complaint,
                        supportCount = viewModel.supportCounts[complaint.complaintId] ?: 0,
                        liked = viewModel.supportedMap[complaint.complaintId] ?: false,
                        onLike = { viewModel.toggleSupport(complaint.complaintId) },
                        onComment = { selectedComplaintId = complaint.complaintId },
                        onShare = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, "${complaint.title}\n\n${complaint.description}")
                            }
                            context.startActivity(Intent.createChooser(intent, "Share Complaint"))
                        }
                    )
                }
            }
        }
    }

    selectedComplaintId?.let { complaintId ->
        CommentBottomSheet(complaintId = complaintId, onDismiss = { selectedComplaintId = null })
    }
}
