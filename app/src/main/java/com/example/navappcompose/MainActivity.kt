package com.example.navappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.navappcompose.ui.theme.NavAppComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {
            NavAppComposeTheme {
                /**
                 * Scaffold come Surface
                 * è una funziona compose che permette
                 * di strutturare un area rettangolare di schermo
                 * come il padding e la margin
                 *
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                } */

                Greeting(name = "Android")
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Wlecome to Compose, $name!",
        modifier = modifier,
        color = Color.Red,
        style = MaterialTheme.typography.bodySmall
    )
}

/**
 * Grazie a @Preview
 * possiamo generare automaticamente
 * una vista di esempio
 */
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NavAppComposeTheme {
        Greeting("Chris")
    }
}