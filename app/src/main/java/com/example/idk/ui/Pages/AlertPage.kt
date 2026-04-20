package com.example.idk.ui.Pages
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
@Composable
fun IDKAlert(
    showDialog: Boolean,
    title: String,
    message: String,
    onDismiss: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            confirmButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Okay", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            title = {
                Text(text = title, fontWeight = FontWeight.Bold , color = Color.Black)
            },
            text = {
                Text(text = message , color = Color.Black)
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(15.dp)
        )
    }
}