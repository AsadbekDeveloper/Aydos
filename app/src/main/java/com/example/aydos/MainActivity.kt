package com.example.aydos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aydos.ui.theme.AydosTheme
import kotlinx.serialization.Serializable
import kotlin.random.Random
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background



@Serializable
object Oyin


@Serializable
object Win

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AydosTheme {
                val nav = rememberNavController()
                NavHost(nav,startDestination = Oyin) {
                    composable<Oyin> {
                        GamePage(onWin = { nav.navigate(Win) })
                    }
                    composable<Win> {
                        WinPage(onAgain = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}

@Composable
fun GamePage(onWin: () -> Unit)
{
    val san = Random.nextInt(1,100)
    var text by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf("1 den 100 ge shekem san oylan") }
    var urinis by remember { mutableStateOf(0) }



    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(20.dp)) {
            Text("Sandı tap",fontSize = 30.sp)
            Spacer(Modifier.height(16.dp))
            TextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Sanıńız") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(Modifier.height(10.dp))
            Button(onClick = {
                val x = text.toIntOrNull()
                if (x != null) {
                    urinis++
                    if (x == san) {
                        onWin()
                    }
                    else if (x > san) {
                        hint = "úlken"
                    } else {
                        hint = "kishi"
                    }
                }
            }) {
                Text("Tekseriw")
            }
            Text(hint)
            Text("Urınıw: $urinis")
        }
    }
}