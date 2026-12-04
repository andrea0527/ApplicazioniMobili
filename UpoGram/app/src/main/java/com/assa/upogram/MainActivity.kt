package com.assa.upogram

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.assa.upogram.ui.theme.UpoGramTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UpoGramTheme {
                MyImagesApp()
            }
        }
    }
}

@Composable
fun MyImagesApp(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "displayImage") {
        composable("displayImage") { DisplayImageScreen(navController) }
        composable("addImage") { AddImageScreen(navController) }
        composable("imageScroll") { ImageScroll(navController) }
    }
}
