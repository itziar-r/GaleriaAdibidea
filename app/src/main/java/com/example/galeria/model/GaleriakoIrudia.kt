package com.example.galeria.model

import android.net.Uri
import androidx.annotation.DrawableRes

enum class IrudiMota {
    ARGAZKIA,
    MARRAZKIA
}

sealed interface IrudiJatorria {
    data class AplikazioIrudia(@param:DrawableRes val id: Int): IrudiJatorria

    data class TelefonoIrudia(val uri: Uri): IrudiJatorria
}

data class GaleriakoIrudia(
    val id: Int,
    val izenburua: String,
    val mota: IrudiMota,
    val jatorria: IrudiJatorria
)
