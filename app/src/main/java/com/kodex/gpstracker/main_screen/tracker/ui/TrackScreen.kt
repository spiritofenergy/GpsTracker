package com.kodex.gpstracker.main_screen.tracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun TrackerScreen() {
    LazyColumn(
        Modifier.fillMaxSize(),

    )
    {
items(15){
    TrackItemUi()
}
    }
}

