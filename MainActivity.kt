package com.animeculture.wallpapers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainWallpaperScreen(
                selectedTab = ...,
                onTabSelect = { ... },
                wallpapers = ...,
                onClick = { /* প্রিভিউ স্ক্রিনে নিয়ে যাবে */ }
            )
        }
    }
}
