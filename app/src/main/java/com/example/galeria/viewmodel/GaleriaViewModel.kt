package com.example.galeria.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GaleriaViewModel : ViewModel() {

    private val hasierakoIrudiak =
    private val _irudiak = MutableStateFlow()

    val irudiak: StateFlow<List<GaleriakoIrudia>> = _irudiak.asStateFlow()
}