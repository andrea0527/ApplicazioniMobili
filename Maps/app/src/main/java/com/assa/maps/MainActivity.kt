package com.assa.maps

import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.IOException
import kotlin.coroutines.resume

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val listaLuoghi = listOf(
                LuogoMappa("Bollente", "E' fresca, toccala!", LatLng(44.6756380282469, 8.470501888825279)),
                LuogoMappa("Disit Alessandria", "Palazzo Bianco in citta' grigia", LatLng(44.92303865202905, 8.617681857060418)),
                LuogoMappa("Disit Vercelli", "Edificio in stile inglese in Piemonte", LatLng(45.33075222175632, 8.42171232132565))
            )

            // Imposta lo zoom e la posizione iniziale della telecamera

            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(listaLuoghi[0].coordinate, 14f)
            }

            val context = LocalContext.current
            var coordinateTrovate by remember { mutableStateOf<LatLng?>(null) }

            LaunchedEffect(Unit) {
                // Cerca l'indirizzo in background quando il Composable viene caricato
                val risultato = ottieniCoordinate(context, "Via Berlingeri 84, Acqui Terme, AL 15011")
                coordinateTrovate = risultato
            }

            // Crea il componente Mappa
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                properties = MapProperties(mapType = MapType.SATELLITE),
                cameraPositionState = cameraPositionState
            ) {
                // Aggiungi i marker per i tuoi luoghi
                PutMarker(luoghi = listaLuoghi)

                coordinateTrovate?.let { coordinate ->
                    Marker(
                        state = MarkerState(position = coordinate),
                        title = "Washington",
                        //snippet = luogo.descrizione
                    )
                }
            }
        }
    }
}


// Struttura dati per i tuoi luoghi
data class LuogoMappa(
    val nome: String,
    val descrizione: String,
    val coordinate: LatLng
)

// Composable dedicato solo alla gestione dei marker
@Composable
fun PutMarker(luoghi: List<LuogoMappa>) {
    for (luogo in luoghi) {
        Marker(
            state = MarkerState(position = luogo.coordinate),
            title = luogo.nome,
            snippet = luogo.descrizione
        )
    }
}

suspend fun ottieniCoordinate(
    context: Context,
    indirizzo: String
): LatLng? {
    return withContext(Dispatchers.IO) {
        val geocoder = Geocoder(context)

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                // Nuovo metodo asincrono per Android 13+
                suspendCancellableCoroutine { continuation ->
                    geocoder.getFromLocationName(indirizzo, 1, object : Geocoder.GeocodeListener {
                        override fun onGeocode(addresses: MutableList<Address>) {
                            val location = addresses.firstOrNull()?.let { LatLng(it.latitude, it.longitude) }
                            continuation.resume(location)
                        }
                        override fun onError(errorMessage: String?) {
                            continuation.resume(null)
                        }
                    })
                }
            } else {
                // Vecchio metodo per Android 12 e inferiori (eseguito in background grazie a Dispatchers.IO)
                @Suppress("DEPRECATION")
                val addresses = geocoder.getFromLocationName(indirizzo, 1)
                addresses?.firstOrNull()?.let { LatLng(it.latitude, it.longitude) }
            }
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }
}
