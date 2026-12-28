package com.assa.record

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.assa.record.ui.theme.RecordTheme
import android.net.Uri
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecordTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    CustomListView()
                }
            }
        }
    }
}
@Preview
@Composable
fun CustomListView() {

    val context = LocalContext.current
    val list = ArrayList<Model>()

    list.add(Model("Voci insolite", R.drawable.laff_alert, "https://it.wikipedia.org/wiki/Wikipedia:Voci_insolite"))
    list.add(Model("30 febbraio", R.drawable.feb1712, "https://it.wikipedia.org/wiki/30_febbraio"))
    list.add(Model("Gran Premio Indianopolis", R.drawable.images, "https://it.wikipedia.org/wiki/69%C2%BA_Gran_Premio_Indianopolis"))
    list.add(Model("Abbracci gratis", R.drawable.juan_mann, "http://it.wikipedia.org/wiki/Abbracci_gratis"))
    list.add(Model("Aeroplanino di carta", R.drawable.carta, "https://it.wikipedia.org/wiki/Aeroplanino_di_carta"))
    list.add(Model("Air guitar", R.drawable.nanami, "https://it.wikipedia.org/wiki/Air_guitar"))
    list.add(Model("Air guitar", R.drawable.aybabtu, "https://it.wikipedia.org/wiki/All_your_base_are_belong_to_us"))

    // 1. Recuperiamo i padding di sicurezza di sistema (sopra e sotto)
    //val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    //val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    LazyColumn(
        contentPadding = WindowInsets.systemBars.asPaddingValues()
        // 2. Applichiamo i padding direttamente al CONTENUTO della lista
        //contentPadding = PaddingValues(
            //top = statusBarPadding + 16.dp,     // Spazio sopra (Status Bar + margine extra)
            //bottom = navigationBarPadding + 32.dp, // Spazio in fondo (Navigation Bar + margine extra per non toccare il bordo)
            //start = 16.dp,
            //end = 16.dp
        //)
    ) {
        itemsIndexed(list) { index, _ ->  //itemsIndexed useful to iterate the element and it stores both index and element contained
            Card(                //Composable like a card to contain information
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(list[index].link))
                    context.startActivity(intent)

                },
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, end = 24.dp),
                elevation = CardDefaults.cardElevation(12.dp),
                colors = CardDefaults.cardColors(MaterialTheme.colorScheme.onPrimary)
            ) {
                Row(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
                    Spacer(modifier = Modifier.width(5.dp))
                    Image(
                        painter = painterResource(id = list[index].image),
                        contentDescription = null,
                        modifier = Modifier
                            .height(80.dp)
                            .width(80.dp)
                            .padding(16.dp)
                            .fillMaxSize()
                            .clip(CircleShape)
                            .aspectRatio(1f)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = list[index].name,
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .align(Alignment.CenterVertically),
                        //color = Color.Black,
                        textAlign = TextAlign.Left
                    )
                }
            }
        }
    }
}