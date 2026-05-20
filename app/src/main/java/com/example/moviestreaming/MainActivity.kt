package com.example.moviestreaming

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import com.example.moviestreaming.ui.theme.MovieStreamingTheme
import com.example.moviestreaming.ui.theme.MyColorScheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieStreamingTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize(),
                    containerColor = MovieStreamingTheme.colorScheme.backgroundColor
                ) { innerPadding ->
                    Text(
                        text = "Hello!",
                        modifier = Modifier.padding(innerPadding),
                        style = TextStyle(
                            color = MovieStreamingTheme.colorScheme.textColor
                        )
                    )
                }
            }
        }
    }
}