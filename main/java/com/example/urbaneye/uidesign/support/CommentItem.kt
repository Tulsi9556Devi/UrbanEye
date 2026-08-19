package com.example.urbaneye.ui.support

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.urbaneye.data.model.Comment
import java.util.concurrent.TimeUnit

@Composable
fun CommentItem(
    comment: Comment
) {

    val timeAgo = remember(comment.createdAt) {

        val diff = System.currentTimeMillis() - comment.createdAt

        when {

            diff < TimeUnit.MINUTES.toMillis(1) ->
                "Just now"

            diff < TimeUnit.HOURS.toMillis(1) ->
                "${TimeUnit.MILLISECONDS.toMinutes(diff)} min ago"

            diff < TimeUnit.DAYS.toMillis(1) ->
                "${TimeUnit.MILLISECONDS.toHours(diff)} hr ago"

            diff < TimeUnit.DAYS.toMillis(2) ->
                "Yesterday"

            else ->
                "${TimeUnit.MILLISECONDS.toDays(diff)} days ago"
        }
    }

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)

    ) {

        Box(

            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),

            contentAlignment = Alignment.Center

        ) {

            Text(

                text = comment.userName
                    .trim()
                    .take(1)
                    .uppercase(),

                color = Color.White,

                fontWeight = FontWeight.Bold

            )

        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(

            modifier = Modifier.weight(1f)

        ) {

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceBetween,

                verticalAlignment = Alignment.CenterVertically

            ) {

                Text(

                    text = comment.userName,

                    fontWeight = FontWeight.Bold,

                    style = MaterialTheme.typography.titleSmall

                )

                Text(

                    text = timeAgo,

                    style = MaterialTheme.typography.labelSmall,

                    color = Color.Gray

                )

            }

            Spacer(modifier = Modifier.height(6.dp))

            Surface(

                color = Color(0xFFF2F6FC),

                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    topEnd = 18.dp,
                    bottomStart = 18.dp,
                    bottomEnd = 18.dp
                )

            ) {

                Text(

                    text = comment.message,

                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 12.dp
                    ),

                    style = MaterialTheme.typography.bodyMedium

                )

            }

        }

    }

}