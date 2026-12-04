package com.example.galeria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.galeria.ui.theme.GaleriaTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.galeria.ui.screens.GaleriaScreen
import com.example.galeria.viewmodel.GaleriaViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GaleriaTheme {
                val vm : GaleriaViewModel = viewModel()
                GaleriaScreen(vm)
            }
        }
    }
}
