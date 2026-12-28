package com.assa.pop_up

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.assa.pop_up.ui.theme.PopUpTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PopUpTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AlertDialogComponent()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AlertDialogComponent() {
    // set state of dialog box
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // below line is used to add button which open our alert dialog
        Button(onClick = { showDialog = true }) {
            Text("Show Alert Dialog")
        }
        if (showDialog) {
            AlertDialog(
                // set dismiss request
                onDismissRequest = { showDialog = false },
                // configure confirm button
                confirmButton = {
                    Button(onClick = { showDialog = false }) {
                        // set button text
                        Text("Confirm")
                    }
                },
                // configure dismiss button
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        // set button text
                        Text("Dismiss")
                    }
                },
                // set icon
                icon = {
                    Icon(imageVector = Icons.Default.Warning, contentDescription = "Warning Icon")
                },
                // set title text
                title = {
                    Text(text = "Alert Dialog Title")
                },
                // set description text
                text = {
                    Text(text = "This is the content of the alert dialog.")
                },
            )
        }
    }
}
