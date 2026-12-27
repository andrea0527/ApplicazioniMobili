package com.example.chat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.layout

data class Messaggio(
    val id: Int,
    val testo: String,
    val isMio: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val messaggiDiProva = listOf(
            Messaggio(1, "Ciao! Come va?", isMio = false),
            Messaggio(2, "Tutto bene grazie! Sto iniziando a creare un'app di chat.", isMio = true),
            Messaggio(3, "Grande! Che tecnologia stai usando?", isMio = false),
            Messaggio(4, "Kotlin e Jetpack Compose su Android Studio.", isMio = true),
            Messaggio(5, "Ottima scelta, è molto più veloce rispetto ai vecchi layout XML.", isMio = false)
        )

        setContent {
            MaterialTheme {
                // Surface crea lo sfondo base dell'app adattandosi al tema (chiaro/scuro)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Richiamiamo la nostra schermata passandole i messaggi di prova
                    SchermataChat(listaMessaggi = messaggiDiProva)
                }
            }
        }
    }
}

@Composable
fun SchermataChat(listaMessaggi: List<Messaggio>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items = listaMessaggi, key = { it.id } ) { singoloMessaggio->
            BollaMessaggio(messaggio =  singoloMessaggio)
        }
    }
}

@Composable
fun BollaMessaggio(messaggio: Messaggio) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if (messaggio.isMio) Alignment.CenterEnd else Alignment.CenterStart
    ){
        Surface(
            // Cambia il colore di sfondo in base al mittente
            color = if (messaggio.isMio) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
            // Modella gli angoli per dare l'effetto "fumetto" (l'angolo in basso a destra o sinistra resta appuntito)
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (messaggio.isMio) 16.dp else 4.dp,
                bottomEnd = if (messaggio.isMio) 4.dp else 16.dp
            ),
            // Impedisce alla bolla di diventare troppo larga, lasciando sempre un po' di spazio sul lato opposto
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            // Il testo vero e proprio dentro la nuvoletta
            Text(
                text = messaggio.testo,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                // Adatta il colore del testo per garantire che sia sempre leggibile sullo sfondo scelto
                color = if (messaggio.isMio) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}