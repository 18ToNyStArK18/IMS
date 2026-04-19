package com.example.idk.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idk.R

data class NotificationData(val title: String, val message: String)
val globalNotifications = mutableListOf<NotificationData>(
    NotificationData(
        title = "Academic Alert",
        message = "Mid-semester results for Numerical Algorithms (H1) have been uploaded. Please check the portal."
    ),
    NotificationData(
        title = "Scout Expedition",
        message = "Commander Erwin has called for a mandatory briefing in the Admin block. Shinzou wo Sasageyo!"
    ),
    NotificationData(
        title = "Mess Update",
        message = "Sanji has prepared a special 'Meat Feast' for the UG2K24 batch tonight. Don't be late or Luffy will eat it all."
    ),
    NotificationData(
        title = "Payroll Processed",
        message = "Your payslip for April 2026 has been generated. You can view the details in the PaySlips section."
    ),
    NotificationData(
        title = "Security Emergency",
        message = "Captain Levi has declared a 'Cleaning Emergency' in the library. Access is restricted until the floor is spotless."
    ),
    NotificationData(
        title = "Hostel Notice",
        message = "Maintenance work in the Nilgiri block is scheduled for tomorrow. Water supply may be interrupted from 10 AM to 2 PM."
    )
)
@Composable
fun Notification(onBack: () -> Unit , onNotificationClick: (Int)->Unit) {
    // 2. Generate 10 dummy notifications
    val dummyNotifications = List(10) { index ->
        NotificationData(
            title = "Notification ${index + 1} about classes being canceled",
            message = "Lorem ipsum dolor sit amet consectetur adipiscing elit quisque faucibus ex sapien vitae pellentesque sem placerat in id cursus mi pretium tellus duis convallis tempus leo eu aenean sed diam urna tempor pulvinar vivamus fringilla lacus nec metus bibendum egestas iaculis massa nisl malesuada lacinia integer nunc posuere ut..."
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // --- TOP BAR ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.back),
                contentDescription = "back",
                modifier = Modifier
                    .padding(start = 30.dp, top = 48.dp)
                    .size(45.dp)
                    .clickable { onBack()}
            )
            Spacer(modifier = Modifier.width(76.dp))
            Image(
                painter = painterResource(id = R.drawable.notifications),
                contentDescription = "Notifications",
                modifier = Modifier
                    .padding(top = 50.dp)
                    .size(width = 139.dp, height = 27.dp),
                contentScale = ContentScale.FillWidth
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            itemsIndexed(globalNotifications) {index, notification ->
                NotificationCard(data = notification, onClick = {onNotificationClick(index)})
            }
        }
    }
}
// 3. The reusable Card Composable
@Composable
fun NotificationCard(data: NotificationData , onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 10.dp).clickable{onClick()}
    ) {
        Image(
            painter = painterResource(id = R.drawable.notificationbox),
            contentDescription = "Notification Background",
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, start = 20.15.dp, bottom = 33.dp , end = 31.5.dp )
        ) {
            Text(
                text = data.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = data.message,
                fontSize = 14.sp,
                color = Color.Black,
                lineHeight = 20.sp,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}