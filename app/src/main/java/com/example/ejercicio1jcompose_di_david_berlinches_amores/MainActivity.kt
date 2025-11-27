package com.example.ejercicio1jcompose_di_david_berlinches_amores

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ejercicio1jcompose_di_david_berlinches_amores.ui.theme.Ejercicio1JCompose_DI_David_Berlinches_AmoresTheme
import kotlin.jvm.java

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio1JCompose_DI_David_Berlinches_AmoresTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Strings(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


val cadenas = listOf(
    "Iván", "Carlos", "Salvador", "Victor", "Mauricio", "Palabra 6", "Palabra 7", "Palabra 8", "Palabra 9", "Palabra 10", "Palabra 11", "Palabra 12", "Palabra 13", "Palabra 14", "Palabra 15", "Palabra 16", "Palabra 17", "Palabra 18", "Palabra 19", "Palabra 20"
)
// LazyColmn es mejor para tener más elementos en una lista, pero Column sería bueno para elementos fijos
@Composable
fun Strings(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    LazyColumn (
        modifier = modifier
            .fillMaxSize()
            .background(Color.Red),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        items(cadenas) { cadena ->
            Text(
                text = cadena,
                modifier = Modifier.padding(8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        item {
            Image(
                painter = painterResource(id = R.drawable.pixnio),
                contentDescription = "Pixnio",
                modifier = Modifier.padding(16.dp)
            )
        }
        item {
            FilledButton(
                Onclick = {
                    val intent = Intent(context, SecondActivity::class.java)
                    context.startActivity(intent)
            }
            )
        }
    }
}

@Composable
fun FilledButton(Onclick: () -> Unit) {
    Button(onClick = Onclick) {
        Text("Siguiente Pantalla")
    }
}

@Preview(showBackground = true)
@Composable
fun StringsPreview() {
    Ejercicio1JCompose_DI_David_Berlinches_AmoresTheme {
        Strings()
    }
}