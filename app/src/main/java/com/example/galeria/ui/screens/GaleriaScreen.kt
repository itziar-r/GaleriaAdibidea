package com.example.galeria.ui.screens

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import com.example.galeria.viewmodel.GaleriaViewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.galeria.R
import com.example.galeria.model.GaleriakoIrudia
import coil.compose.AsyncImage
import com.example.galeria.model.IrudiJatorria
import com.example.galeria.model.IrudiMota

@Composable
fun GaleriaScreen(vm: GaleriaViewModel, modifier : Modifier)
{
    val irudiak = vm.irudiak.collectAsState()

    Scaffold(
        modifier = modifier,
        topBar = { GaleriaTopBar() },
        floatingActionButton = { FAB() }
    ) { innerPadding ->
        LazyColumn (
            modifier = modifier.fillMaxSize().padding(innerPadding)
        )
        {
            items(irudiak//, { it.id}) { irudia ->
                IrudiTxartela(irudia, modifier)
            }
        }


    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GaleriaTopBar(

) {
    TopAppBar(
        title = { Text("Nire galeria") }
    )
}

@Composable
private fun FAB(

) {
    FloatingActionButton(
        onClick = {}
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_add),
            contentDescription = "Irudia gehitu"
        )
    }
}

@Composable
private fun IrudiTxartela (irudia: GaleriakoIrudia, modifier: Modifier) {
    val eredua = when (val jatorria = irudia.jatorria) {
        is IrudiJatorria.AplikazioIrudia -> jatorria.id
        is IrudiJatorria.TelefonoIrudia -> jatorria.uri
    }
    Column {
        Box (modifier = modifier) {
            AsyncImage (
                model = eredua,
                contentDescription = irudia.izenburua,
                modifier = modifier.fillMaxSize()
            )
            Icon (
                painter = painterResource(
                    if(irudia.mota == IrudiMota.ARGAZKIA)
                            R.drawable.ic_photo
                        else
                            R.drawable.ic_palette
                ),
                contentDescription = "Irudia",
                modifier = Modifier
                    .align ( Alignment.TopEnd )
                    .size (20.dp)
            )
        }
        Text (irudia.izenburua)
    }
}