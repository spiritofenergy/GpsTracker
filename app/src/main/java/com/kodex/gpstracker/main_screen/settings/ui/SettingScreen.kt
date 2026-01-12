package com.kodex.gpstracker.main_screen.settings.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kodex.gpstracker.custom_ui.CustomDropDownMenu
import com.kodex.gpstracker.main_screen.settings.data.ColorPickerData


@Composable
fun SettingsScreen() {
    val optionUpdateTime = listOf("3000", "5000", "10000")
    val optionPriority = listOf("Low", "Medium", "Higt")
    val optionsTrackLineWidth = listOf("5", "10", "15")
    val optionsTrackLineColor = listOf(
        ColorPickerData(color = Color.Blue),
        ColorPickerData(color = Color.Red),
        ColorPickerData(color = Color.Green),
        ColorPickerData(color = Color.Magenta),
    )

    val selectedUpdateTime = remember {
        mutableStateOf(optionUpdateTime[0])
    }
    val selectedPriority = remember {
        mutableStateOf(optionPriority[0])
    }
    val selectedTrackLineWidth = remember {
        mutableStateOf(optionsTrackLineWidth[0])
    }

    val colorListState = remember {
        mutableStateOf(optionsTrackLineColor)
    }

    Column(
        Modifier.fillMaxSize()
            .padding(16.dp)
    )
    {
        Text(
            text = "Local update time",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )
        CustomDropDownMenu(
            option = optionUpdateTime,
            selectedOption = selectedUpdateTime.value,
            ){ selectedOption ->
            selectedUpdateTime.value = selectedOption
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Priority",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )

        CustomDropDownMenu(
            option = optionPriority,
            selectedOption = selectedPriority.value,
        ){ selectedOption ->
            selectedPriority.value = selectedOption
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Track Line Color",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black,

        )

        CustomDropDownMenu(
            option = optionsTrackLineWidth,
            selectedOption = selectedTrackLineWidth.value,
        ){ selectedOption ->
            selectedTrackLineWidth.value = selectedOption
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(colorListState.value){colorPickerData->
                    ColorPickerItem(colorPickerData) {
                        colorListState.value = colorListState.value.map { cpd ->
                            cpd.copy(
                                isChecked = cpd.color == colorPickerData.color
                            )
                        }
                    }
                Spacer(modifier = Modifier.width(6.dp))
            }

        }
    }
}
