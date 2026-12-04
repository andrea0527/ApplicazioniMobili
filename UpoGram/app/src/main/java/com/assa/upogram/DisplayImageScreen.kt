package com.assa.upogram

import android.content.Intent
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayImageScreen(navController: NavController) {

    val imageViewModel: ImageViewModel = viewModel()  //Inizialize ViewModel
    val imageList by imageViewModel.imageList.collectAsState()

    var currentImage by remember { mutableStateOf<ImageData?>(null) }

    LaunchedEffect(Unit) { //First thing to do when the screen is launched
        imageViewModel.fetchImages()
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ){
        result ->
        val uri = result.data?.data
        if (uri != null && currentImage != null) {
            imageViewModel.deleteImage(currentImage!!) //Il !! indica che non è nullo
            imageViewModel.uploadImage(uri)
            currentImage=null
        }
    }

    Scaffold(
        topBar = { //TopBar with a title and a “refresh” button
            TopAppBar(
                title = {Text("UpoGram")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                ),
                actions = {
                    IconButton(onClick = {imageViewModel.fetchImages()}){
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("addImage") },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            LazyVerticalStaggeredGrid(					//Grid to show images
                columns = StaggeredGridCells.Adaptive(150.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(imageList) { imageItem ->  //Part of the coil library to show images from internet
                    Box(modifier = Modifier.padding(4.dp)
                        .clickable{
                            navController.navigate("imageScroll")
                        }) {
                        AsyncImage(
                            model=imageItem.imageURL,
                            contentDescription = null,
                            modifier = Modifier.fillMaxWidth()
                        )
                        IconButton(onClick = {
                            imageViewModel.deleteImage(imageItem)
                        }, modifier = Modifier.align(Alignment.TopEnd)
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }
    }
}
