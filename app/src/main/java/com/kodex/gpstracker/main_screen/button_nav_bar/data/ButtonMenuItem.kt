package com.kodex.gpstracker.main_screen.button_nav_bar.data

 import com.kodex.gpstracker.R

sealed class ButtonMenuItem(val title: String, val iconId: Int) {
     data object Home: ButtonMenuItem("Home", R.drawable.ic_home)
     data object Settings: ButtonMenuItem("Settings", R.drawable.ic_settings)
     data object Track: ButtonMenuItem("Track", R.drawable.ic_tracker)
}