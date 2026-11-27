package com.assa.web_browser

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.assa.web_browser.ui.theme.Web_BrowserTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Web_BrowserTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    OpenWebViewIntent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun OpenWebViewIntent(modifier: Modifier = Modifier) {
    val context =LocalContext.current
    fun openWebViewIntent(){
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.uniupo.it"))
        context.startActivity(intent)
    }
    Button(
        onClick = {
            openWebViewIntent()
        }
    ) {
        Text("Start browser")
    }
}
