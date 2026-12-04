package com.assa.upogram

import android.content.Intent
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage


@Composable
fun AddImageScreen(navController: NavController) {

    val imageViewModel: ImageViewModel = viewModel()
    val context = LocalContext.current

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val uri = result.data?.data
        if (uri != null) {
            imageViewModel.uploadImage(uri)
            Toast.makeText(context, "Image stored successfully", Toast.LENGTH_SHORT).show()
        }
        navController.popBackStack()
    }
    LaunchedEffect(Unit) { //To open the gallery
        val galleryIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        galleryLauncher.launch(galleryIntent)
    }
}

@Composable
fun ImageGalleryGrid(
    imageUrls: List<String>,
    modifier: Modifier = Modifier.Companion
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 150.dp), // Si adatta alla larghezza dello schermo
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = imageUrls,
            key = { url -> url } // Evita ricomposizioni inutili durante lo scroll
        ) { imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = "Immagine galleria",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f) // Rende ogni cella quadrata
                    .clip(RoundedCornerShape(12.dp))
            )
        }
    }
}