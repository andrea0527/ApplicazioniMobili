package com.assa.now

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.assa.now.ui.theme.NOWTheme
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NOWTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    whatstimeis(
                        name = "Time not set yet!",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun whatstimeis(name: String, modifier: Modifier = Modifier) {
    var dynamicText by remember { mutableStateOf("$name!") }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    { Text(
        text = "Hello World!!",
        modifier = modifier
    )
        Text(
            text = dynamicText,
            modifier = modifier
        )
        Button( onClick = { dynamicText= Date().toString() }) {
            Text(text = "Update date and time!")
        }
    }
}


