package com.assa.email

import android.content.Context
import android.os.Bundle
import android.content.Intent
import android.content.Intent.ACTION_SEND
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.assa.email.ui.theme.EmailTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EmailTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EmailOpener(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun  EmailOpener(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    fun shareText(context: Context) {
        val sendIntent: Intent = Intent().apply {
            action = ACTION_SEND
            putExtra(Intent.EXTRA_SUBJECT,"Test con Android Sharesheet")
            putExtra(Intent.EXTRA_TEXT,"Scusi la ripetizione,  per un test")
            putExtra(Intent.EXTRA_EMAIL,arrayOf("massimo.canonico@uniupo.it"))

            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null)
        context.startActivity(shareIntent)
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Button(
            onClick = {
                shareText(context)
            }
        ) {
            Text("Send Email")
        }
    }
}

