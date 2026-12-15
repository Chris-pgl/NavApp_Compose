package com.example.navappcompose

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class Test: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {

        }
    }
}




@Composable
fun displayImage(){

    //load image from r.drawable
    // painter è un oggetto che permette di visualizzare
    // una immagine su schermo
    // painter in JetPack è responsabile della decodifica dell'immagine
    val myImagePainter = painterResource(id = R.drawable.first)

    // ora associamo il painter al composable
    Image(painter = myImagePainter,
        modifier = Modifier.padding(16.dp),
        contentDescription = "Image for test the painter")
}

@Composable
fun FilledButton(onClick: () -> Unit){
    Button(onClick = {onClick()}
    ){
        Text(text = "Click Me")
    }
}

@Composable
fun FilledTonal(onClick: () -> Unit){
    FilledTonalButton(onClick= { onClick()}){
        Text(text = "Filled Toanl Button")
    }
}


@Preview(showBackground = true)
@Composable
fun JetPreview(){
     FilledButton({  Log.v("TAGY", "Button Clicked")})
}