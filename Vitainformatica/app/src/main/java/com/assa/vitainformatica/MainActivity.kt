package com.assa.vitainformatica

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Checkbox
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.assa.vitainformatica.ui.theme.VitaInformaticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VitaInformaticaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CheckboxExample()
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CheckboxExample() {
    val context = LocalContext.current

    var bravoInformaticoChecked by remember { mutableStateOf(false) }
    var ragazzaChecked by remember { mutableStateOf(false) }
    var sanoDiMenteChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Scegli le tue opzioni",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }



    Column(modifier = Modifier.padding(start = 40.dp, top = 180.dp)) {
        //todoList.forEach { todoItem ->
            //var checkedItem by remember {
                //mutableStateOf(false)
            //}
        // 1

        val selectedOrder = remember { mutableStateListOf<Int>() }

        Row (verticalAlignment = Alignment.CenterVertically){
            Checkbox(
                checked = selectedOrder.contains(0),
                onCheckedChange = {
                    if (selectedOrder.contains(0)) selectedOrder.remove(0)
                    else selectedOrder.add(0)
                    if (selectedOrder.size > 2) {
                        var oldestIndex = selectedOrder.first()
                        selectedOrder.remove(oldestIndex)
                    }
                }
            )
            Text(text = "Essere un bravo informatico", fontSize = 22.sp)
        }

        // 2
        Row (verticalAlignment = Alignment.CenterVertically){
            Checkbox(
                checked = selectedOrder.contains(1),
                onCheckedChange = {
                    if (selectedOrder.contains(1)) selectedOrder.remove(1)
                    else selectedOrder.add(1)
                    if (selectedOrder.size > 2) {
                        var oldestIndex = selectedOrder.first()
                        selectedOrder.remove(oldestIndex)
                    }
                }
            )
            Text(text = "Avere una ragazza", fontSize = 22.sp)
        }

        // 3
        Row (verticalAlignment = Alignment.CenterVertically){
            Checkbox(
                checked = selectedOrder.contains(2),
                onCheckedChange = {
                    if (selectedOrder.contains(2)) selectedOrder.remove(2)
                    else selectedOrder.add(2)
                    if (selectedOrder.size > 2) {
                        var oldestIndex = selectedOrder.first()
                        selectedOrder.remove(oldestIndex)
                    }
                }
            )
            Text(text = "Essere sano di mente", fontSize = 22.sp)
        }
    }
}

