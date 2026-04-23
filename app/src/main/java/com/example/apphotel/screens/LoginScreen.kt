package com.example.apphotel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: androidx.navigation.NavController) { // Recibe el controlador de navegación

    // --- 1. DEFINICIÓN DE COLORES ---
    val backgroundColor = Color(0xFF00BCD4) // Cyan para el fondo principal
    val buttonColor = Color(0xFFE91E63)     // Rosado para el botón
    val yellowIconColor = Color(0xFFFFC107) // Amarillo para el círculo del logo

    // --- 2. VARIABLES DE ESTADO (Memoria de la pantalla) ---
    // Guardan lo que el usuario escribe en los campos de texto
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // --- 3. CONTENEDOR PRINCIPAL ---
    // Apila todos los elementos de arriba hacia abajo
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa toda la pantalla
            .background(backgroundColor) // Pinta todo de Cyan
            .padding(24.dp), // Margen general para que nada pegue en los bordes
        horizontalAlignment = Alignment.CenterHorizontally // Centra el contenido en el medio de la pantalla
    ) {

        // --- BOTÓN DE VOLVER ---
        // Usamos Row para alinear elementos horizontalmente.
        // Aquí lo usamos para empujar el ícono hacia la izquierda (Start)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack, // Ícono de flecha
                contentDescription = "Volver",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- TÍTULO PRINCIPAL ---
        Text(
            text = "HOTEL COLONIAL",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- LOGO CIRCULAR (TRUCO VISUAL) ---
        // Surface es como un "pedazo de papel" al que le podemos dar forma y color.
        Surface(
            shape = CircleShape, // Lo volvemos un círculo perfecto
            color = yellowIconColor, // Lo pintamos de amarillo
            modifier = Modifier.size(80.dp) // Le damos un tamaño de 80x80
        ) {
            // Box nos permite centrar elementos dentro del Surface
            Box(contentAlignment = Alignment.Center) {
                Text("🏢", fontSize = 32.sp) // Un emoji gigante simulando el logo del hotel
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- SUBTÍTULO Y DESCRIPCIÓN ---
        Text(
            text = "Popayán",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Inicia sesion para gestionar tus\nreservas y acceder a servicios\nexclusivos.",
            color = Color.White,
            fontSize = 14.sp,
            textAlign = TextAlign.Center, // Centra el texto de este párrafo
            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
        )

        // --- CAMPO DE TELÉFONO ---
        OutlinedTextField(
            value = phone, // Muestra la variable 'phone'
            onValueChange = { phone = it }, // Actualiza la variable cuando el usuario escribe
            placeholder = { Text("+57 (300) 000-0000", color = Color.Gray) }, // Texto fantasma
            modifier = Modifier.fillMaxWidth(),
            // Quitamos los bordes feos y pintamos el fondo de blanco para un diseño limpio
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp) // Bordes redondeados
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- CAMPO DE CONTRASEÑA ---
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("********", color = Color.Gray) },
            visualTransformation = PasswordVisualTransformation(), // Oculta lo escrito con puntitos
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- BOTÓN INICIAR SESIÓN ---
        Button(
            onClick = { navController.navigate("home") }, // Al hacer clic, viajamos a la pantalla "home"
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor), // Color rosado
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp) // Botón con forma de píldora
        ) {
            Text("INICIAR SESION", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- TEXTO CLICKABLE (IR A REGISTRO) ---
        Text(
            text = "No tienes cuenta? Registrate",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            // ¡MAGIA! Convertimos un simple texto en un botón invisible que nos lleva al registro
            modifier = Modifier.clickable {
                navController.navigate("register") // Navegamos a la ruta "register"
            }
        )
    }
}