package com.example.navappcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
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

        /**
         * SetContent è una funzione che permette di
         * inizializzare l'interfaccia utente
         * passandogli
         * le funzioni create come Greeting o FilledButton
         */
        setContent {
            Column() {
                //Greeting("Android")
                FilledTonal { Log.v("TAGY", "Button TOnal Filled Clicked") }
                FilledButton(
                    { Log.v("TAGY", "Button Clicked") },
                )
            }

            /** NavAppComposeTheme {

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
                }
                //Greeting(name = "Android")
            }*/
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier
        .padding(all = 16.dp)
        .border(6.dp, Color.Red)
        .padding(16.dp)
        .border(2.dp, Color.Blue)
        .padding(4.dp)) {
        Text(modifier = modifier.padding(start = 27.dp),
            text = "Hello Compose, $name!",
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.Serif,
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
                .padding(start = 2.dp),
            textDecoration = TextDecoration.Underline)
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