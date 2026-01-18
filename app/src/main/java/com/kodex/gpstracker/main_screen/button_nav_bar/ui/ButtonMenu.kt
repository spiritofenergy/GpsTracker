package com.kodex.gpstracker.main_screen.button_nav_bar.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.TextRange
import com.kodex.gpstracker.R
import com.kodex.gpstracker.main_screen.button_nav_bar.data.ButtonMenuItem

@Composable
fun ButtonMenu (
    selectedItemTitle: String,
    onItemClick: (String)-> Unit
){
    val items = listOf(
        ButtonMenuItem.Home,
        ButtonMenuItem.Track,
        ButtonMenuItem.Settings
    )
    NavigationBar(modifier = Modifier.fillMaxWidth()) {

        items.forEach { item ->
            val title = stringResource(item.titleResId)
            NavigationBarItem(
                selected = selectedItemTitle == title,
                onClick = {
                        onItemClick(title)
                },
                icon = {
                    Icon(
                        painter = painterResource(item.iconId),
                        contentDescription = "Home"
                    )
                },
                label = {
                    Text(text = title)
                }
            )
        }




    }
}