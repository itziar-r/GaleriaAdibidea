package com.example.galeria.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun GaleriaScreen(vm: GaleriaViewModel) {
    val irudiak = vm.irudiak.collectAsState()
    var dialogoaErakutsi by remember { mutableStateOf(false) }
    val hautatzailea = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> vm.hautaketaAmaitu(uri) }

    val saretaIkuspegia by vm.saretaIkuspegia.collectAsState()

    fun irudiaHautatu(mota: IrudiMota) {
        dialogoaErakutsi = false
        vm.hautaketaPrestatu(mota)
        hautatzailea.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }
    Scaffold(
        topBar = {
            GaleriaTopBar(
                saretaIkuspegia,
                onIkuspegiaAldatu = { vm.ikuspegiaAldatu() }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { dialogoaErakutsi = true }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Irudia gehitu"
                )
            }
        }
    ) { innerPadding ->
        if (saretaIkuspegia) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize()
                    .padding(innerPadding),
            ) {
                items(irudiak.value, key = { it.id }) { irudia ->
                    IrudiTxartela(irudia)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
            {
                items(irudiak.value, key = { it.id }) { irudia ->
                    IrudiTxartela(irudia)
                }
            }
        }
        if (dialogoaErakutsi) {
            AlertDialog(
                onDismissRequest = { dialogoaErakutsi = false },
                title = { Text("Irudi mota") },
                text = { Text("Aukeratu irudi mota eta ostean hautatu irudia") },
                confirmButton = {
                    TextButton(onClick = { irudiaHautatu(IrudiMota.ARGAZKIA) }) {
                        Text("Argazkia")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { irudiaHautatu(IrudiMota.MARRAZKIA) }) {
                        Text("Marrazkia")
                    }
                }
            )
        }


    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GaleriaTopBar(
    saretaIkuspegia: Boolean,
    onIkuspegiaAldatu: () -> Unit

) {
    TopAppBar(
        title = { Text("Nire galeria") },
        actions = {
            IconButton(onClick = onIkuspegiaAldatu) {
                Icon(
                    painter = painterResource(
                        if (saretaIkuspegia) R.drawable.ic_grid_view
                        else R.drawable.ic_list
                    ),
                    contentDescription = if (saretaIkuspegia) {
                        "Zerrenda erakutsi"
                    } else {
                        "Sareta erakutsi"
                    }
                )
            }
        }
    )
}

@Composable
private fun IrudiTxartela(irudia: GaleriakoIrudia) {
    val eredua = when (val jatorria = irudia.jatorria) {
        is IrudiJatorria.AplikazioIrudia -> jatorria.id
        is IrudiJatorria.TelefonoIrudia -> jatorria.uri
    }
    Column {
        Box {
            AsyncImage(
                model = eredua,
                contentDescription = irudia.izenburua,
                modifier = Modifier.fillMaxSize()
            )
            Icon(
                painter = painterResource(
                    if (irudia.mota == IrudiMota.ARGAZKIA)
                        R.drawable.ic_photo
                    else
                        R.drawable.ic_palette
                ),
                contentDescription = "Irudia",
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(20.dp)
            )
        }
        Text(irudia.izenburua)
    }
}