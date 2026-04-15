package com.example.exoplayerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class PlayerT: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val videoUrl = "https://storage.googleapis.com/exoplayer-test-media-0/play.mp3"
            VideoPlayerScreen(url = videoUrl)
        }


    }
}