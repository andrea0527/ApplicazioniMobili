package com.assa.upogram

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight

@Composable
fun ImageScroll(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val imageViewModel: ImageViewModel = viewModel()  //Inizialize ViewModel
    val imageList by imageViewModel.imageList.collectAsState()

    LaunchedEffect(Unit) {
        imageViewModel.fetchImages()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp) // Spazio tra un post e l'altro
    ) {
        items(
            items = imageList,
            key = { image -> image.imageName } // Usa la stringa imageName come chiave unica
        ) { image ->
            FeedPostItem(imageUrl = image.imageURL) // Passa solo l'URL (String)
        }
    }
}

@Composable
fun FeedPostItem(
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // 1. Intestazione (Avatar + Nome + Descrizione)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Placeholder Icona / Avatar circolare
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE0E0E0))
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Placeholder avatar",
                    tint = Color(0xFF757575),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Placeholder Nome e Descrizione impilati
            Column {
                Text(
                    text = "Nome Autore", // Placeholder nome
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Descrizione o timestamp", // Placeholder descrizione
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 2. Immagine principale con ombra e angoli arrotondati
        Surface(
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Immagine del post",
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(Color(0xFFEEEEEE)), // Sfondo durante il caricamento
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f) // Proporzione rettangolare simile allo screenshot
            )
        }
    }
}