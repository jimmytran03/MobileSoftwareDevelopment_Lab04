package com.example.landscapeorportrait

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.landscapeorportrait.ui.theme.LandscapeorPortraitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var config: Configuration = resources.configuration
        setContent {
            if(config.orientation == Configuration.ORIENTATION_PORTRAIT)
                Text("View is portrait")
            else
                Text("View is Landscape")
        }
    }
}

