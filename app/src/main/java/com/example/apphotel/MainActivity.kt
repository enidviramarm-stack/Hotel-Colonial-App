package com.example.apphotel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.apphotel.screens.LoginScreen // Importamos tu nueva pantalla
import com.example.apphotel.ui.theme.AppHotelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Esto permite que tu app ocupe toda la pantalla (incluyendo debajo de la barra de estado)
        enableEdgeToEdge()

        setContent {
            AppHotelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Usamos un Box para aplicar el espacio (padding) de los bordes
                    // y así evitar que tu diseño quede tapado por la hora o la batería
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavigation()// ¡Aquí llamamos a tu pantalla!
                    }
                }
            }
        }
    }
}