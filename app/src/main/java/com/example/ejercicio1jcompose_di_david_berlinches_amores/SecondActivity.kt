package com.example.ejercicio1jcompose_di_david_berlinches_amores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ejercicio1jcompose_di_david_berlinches_amores.ui.theme.Ejercicio1JCompose_DI_David_Berlinches_AmoresTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ejercicio1JCompose_DI_David_Berlinches_AmoresTheme {

            }
        }
    }
}

val cadenas2 = listOf(
    "Iván", "Carlos", "Salvador", "Victor", "Mauricio", "Palabra 6", "Palabra 7", "Palabra 8", "Palabra 9", "Palabra 10", "Palabra 11", "Palabra 12", "Palabra 13", "Palabra 14", "Palabra 15", "Palabra 16", "Palabra 17", "Palabra 18", "Palabra 19", "Palabra 20"
)
@Composable
fun SecondString() {
    Row (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue)
            .padding(16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically

    ) {

    }
}