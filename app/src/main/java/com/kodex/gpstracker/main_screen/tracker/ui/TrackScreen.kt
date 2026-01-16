package com.kodex.gpstracker.main_screen.tracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlin.collections.emptyList


@Composable
fun TrackerScreen(
    viewModel: TrackScreenViewModel = hiltViewModel()
) {
    val trackList = viewModel.trackList.collectAsState(initial = emptyList())

    LazyColumn(
        Modifier.fillMaxSize()
            .padding((8.dp))

    )
    {
items(trackList.value){trackItem->
    TrackItemUi(trackItem)
    Spacer(Modifier.padding(5.dp))
}
    }
}

