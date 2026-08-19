package com.example.urbaneye.ui.support

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.urbaneye.viewmodel.CommentViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentBottomSheet(

    complaintId: String,

    onDismiss: () -> Unit

) {

    val viewModel: CommentViewModel = viewModel()

    var message by remember {

        mutableStateOf("")

    }

    LaunchedEffect(complaintId) {

        viewModel.loadComments(complaintId)

    }

    ModalBottomSheet(

        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(

            topStart = 28.dp,

            topEnd = 28.dp

        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)

        ) {

            Spacer(Modifier.height(8.dp))

            Box(

                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(45.dp)
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)

            )

            Spacer(Modifier.height(18.dp))

            Text(

                text = "Comments",

                style = MaterialTheme.typography.headlineSmall,

                fontWeight = FontWeight.Bold

            )

            Text(

                text = "${viewModel.comments.size} Comments",

                color = Color.Gray

            )

            Spacer(Modifier.height(18.dp))

            if (viewModel.comments.isEmpty()) {

                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 60.dp),

                    contentAlignment = Alignment.Center

                ) {

                    Text(

                        "Be the first to comment 💙",

                        color = Color.Gray

                    )

                }

            } else {

                LazyColumn(

                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 350.dp),

                    verticalArrangement = Arrangement.spacedBy(12.dp)

                ) {

                    items(

                        viewModel.comments,

                        key = {

                            it.commentId

                        }

                    ) {

                        CommentItem(

                            comment = it

                        )

                    }

                }

            }

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(

                value = message,

                onValueChange = {

                    message = it

                },

                modifier = Modifier.fillMaxWidth(),

                placeholder = {

                    Text("Write something...")

                },

                shape = RoundedCornerShape(22.dp),

                trailingIcon = {

                    IconButton(

                        enabled = message.trim().isNotEmpty() && !viewModel.isSending,

                        onClick = {

                            viewModel.sendComment(
                                complaintId,
                                message
                            )

                            message = ""

                        }

                    ) {

                        if (viewModel.isSending) {

                            CircularProgressIndicator(

                                modifier = Modifier.size(18.dp),

                                strokeWidth = 2.dp

                            )

                        } else {

                            Icon(

                                imageVector = Icons.Default.Send,

                                contentDescription = "Send",

                                tint = MaterialTheme.colorScheme.primary

                            )

                        }

                    }
                }

            )

            Spacer(Modifier.height(20.dp))

        }

    }

}