package com.example.navappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Wlecome to Compose, $name!",
            fontSize = 24.sp,
            modifier = modifier
                .padding(14.dp)
                .background(Color.Blue),
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.Cursive,
            color = Color.Red,
            style = MaterialTheme.typography.bodySmall,
            //Possiamo anche combinare più textDecoration
            textDecoration = TextDecoration.combine(
                listOf(
                    TextDecoration.Underline,
                    TextDecoration.LineThrough
                )
            )
        )

        Text(text = "Download it from PlayStore",
            modifier = modifier
                .padding(15.dp,1.dp))
    }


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