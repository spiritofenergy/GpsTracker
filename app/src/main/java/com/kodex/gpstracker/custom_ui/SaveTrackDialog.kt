package com.kodex.gpstracker.custom_ui

import android.app.AlertDialog
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.kodex.gpstracker.utils.TimeUtils

@Composable
fun SaveTrackDialog(
    title: String,
    showDialog: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var trackName by remember { mutableStateOf("") }

    if (showDialog){
        AlertDialog(
            onDismissRequest = {
                onDismiss()
                trackName = ""
              },
            confirmButton = {
                Button(
                    onClick = {
                        onDismiss()
                        trackName = ""
                    }
                ) {
                    Text(text = "Cansel")
                }
                Button(
                    onClick = {
                        onConfirm(
                            trackName.ifEmpty {
                                "Track_${TimeUtils.getTrackTimeName()}"
                            })
                        trackName = ""
                    }
                ) {
                    Text(text = "Ok")
                }
            },
            title = {
                Text(text = title,
                    color = Color.Black,
                    fontSize = 20.sp
                )
            },
            text = {
                TextField(
                    value = trackName,
                    onValueChange = { text ->
                        trackName = text
                    },
                    label = {
                        Text(text = "EnterTrack name")
                    }
                )
            }
        )
    }
}