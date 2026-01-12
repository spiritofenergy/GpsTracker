package com.kodex.gpstracker.main_screen.tracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview(showBackground = true)
@Composable
fun TrackItemUi() {
    Card(
        modifier = Modifier.fillMaxWidth()
            .background(color = Color.LightGray)
            .padding(3.dp)

    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            )
        {
            Text(
                text = "Date: 12-03-2025",
                color = Color.Blue
            )
            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "Track Name",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(5.dp))

            Text(text = "Time: 01:56:34",
                color = Color.Red)

            Spacer(modifier = Modifier.height(5.dp))

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    text = "Distance: 12 km",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    Icons.Default.Delete,
                    contentDescription = ""
                )
            }
        }
    }
}