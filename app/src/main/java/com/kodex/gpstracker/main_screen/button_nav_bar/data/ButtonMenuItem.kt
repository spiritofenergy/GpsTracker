package com.kodex.gpstracker.main_screen.button_nav_bar.data

 import com.kodex.gpstracker.R

sealed class ButtonMenuItem(val titleResId: Int, val iconId: Int) {
     data object Home: ButtonMenuItem(R.string.home, R.drawable.ic_home)
     data object Settings: ButtonMenuItem(R.string.settings, R.drawable.ic_settings)
     data object Track: ButtonMenuItem(R.string.tracks, R.drawable.ic_tracker)
}