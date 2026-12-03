package com.example.galeria.viewmodel

import androidx.lifecycle.ViewModel
import com.example.galeria.R
import com.example.galeria.model.GaleriakoIrudia
import com.example.galeria.model.IrudiJatorria
import com.example.galeria.model.IrudiMota
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GaleriaViewModel : ViewModel() {

    private data class HasierakoIrudia(
        val izenburua: String,
        val mota: IrudiMota,
        val drawableId: Int
    )


    private val hasierakoIrudiak = listOf(
        HasierakoIrudia("Esne bidea",IrudiMota.ARGAZKIA, R.drawable.esne_bidea),
        HasierakoIrudia("Paisaia marraztua", IrudiMota.MARRAZKIA, R.drawable.paisaia_marrazkia),
        HasierakoIrudia("Lurra", IrudiMota.ARGAZKIA, R.drawable.lurra),
        HasierakoIrudia("Itsasontzia", IrudiMota.MARRAZKIA, R.drawable.itsasontzia),
        HasierakoIrudia("Ilargia", IrudiMota.ARGAZKIA, R.drawable.ilargia),
        HasierakoIrudia("Etxea", IrudiMota.MARRAZKIA, R.drawable.etxea),
        HasierakoIrudia("Marte", IrudiMota.ARGAZKIA, R.drawable.marte),
        HasierakoIrudia("Lorea", IrudiMota.MARRAZKIA, R.drawable.lorea),
        HasierakoIrudia("Jupiter", IrudiMota.ARGAZKIA, R.drawable.jupiter),
        HasierakoIrudia("Arraina", IrudiMota.MARRAZKIA, R.drawable.arraina)

    )
    private val _irudiak = MutableStateFlow(
        hasierakoIrudiak.mapIndexed { index, irudia ->
            GaleriakoIrudia(
                index + 1,
                izenburua = irudia.izenburua,
                mota = irudia.mota,
                jatorria = IrudiJatorria.AplikazioIrudia(irudia.drawableId)
            )
        }
    )

    val irudiak: StateFlow<List<GaleriakoIrudia>> = _irudiak.asStateFlow()
}