package com.example.apphotel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController) { // Recibe el controlador para poder navegar

    // 1. DEFINICIÓN DE COLORES
    val backgroundColor = Color(0xFFF5F5F5) // Un gris súper clarito para el fondo general
    val cyanColor = Color(0xFF00BCD4)       // Cyan para la cabecera
    val buttonColor = Color(0xFFE91E63)     // Rosado para el botón de cerrar sesión

    // CONTENEDOR PRINCIPAL
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa toda la pantalla
            .background(backgroundColor) // Pinta el fondo de gris claro
    ) {

        // --- 1. CABECERA (Header) ---
        // Usamos Box porque nos permite crear esa forma bonita en la parte superior
        Box(
            modifier = Modifier
                .fillMaxWidth() // Ancho completo
                // Aquí está el truco: pintamos el fondo de Cyan, pero le decimos que
                // solo redondee las esquinas de abajo (bottomStart y bottomEnd) a 32 píxeles.
                .background(cyanColor, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .padding(start = 24.dp, end = 24.dp, top = 48.dp, bottom = 32.dp)
        ) {
            // Row alinea el botón de atrás y el texto de "Mi Perfil" en la misma línea
            Row(verticalAlignment = Alignment.CenterVertically) {

                // Botón para regresar a la pantalla anterior (Inicio)
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                }

                Spacer(modifier = Modifier.width(8.dp)) // Pequeño espacio horizontal
                Text("Mi Perfil", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(32.dp)) // Espacio vertical bajo la cabecera

        // --- 2. FOTO Y DATOS DEL USUARIO ---
        // Centramos todo verticalmente para que la foto y los textos queden alineados
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Este Box simula la foto de perfil
            Box(
                modifier = Modifier
                    .size(100.dp) // Tamaño cuadrado de 100x100
                    .clip(CircleShape) // ¡MAGIA!: Recorta ese cuadrado para convertirlo en un círculo perfecto
                    .background(Color.LightGray), // Lo pintamos de gris mientras no haya foto real
                contentAlignment = Alignment.Center // Centra el ícono de la personita adentro
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(60.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("User", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("user@email.com", fontSize = 16.sp, color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 3. MENÚ DE OPCIONES ---
        // Aquí llamamos a la función que creaste abajo (ProfileMenuOption) para no repetir código
        ProfileMenuOption(icon = Icons.Default.DateRange, title = "Mis Reservas")
        ProfileMenuOption(icon = Icons.Default.CreditCard, title = "Métodos de Pago")

        // ¡SÚPER TRUCO DE DISEÑO!
        // El weight(1f) toma absolutamente todo el espacio vacío que sobra en la pantalla.
        // Al hacer esto, empuja obligatoriamente todo lo que esté debajo (el botón de cerrar sesión)
        // hasta el fondo de la pantalla.
        Spacer(modifier = Modifier.weight(1f))

        // --- 4. BOTÓN CERRAR SESIÓN ---
        Button(
            onClick = {
                // Al cerrar sesión, navegamos de vuelta a la pantalla de "login"
                navController.navigate("login") {
                    // popUpTo(0) es un método de seguridad: destruye absolutamente TODO el historial
                    // de navegación. Así garantizamos que si el usuario presiona el botón "Atrás"
                    // de su teléfono, se salga de la app en lugar de volver a ver su perfil.
                    popUpTo(0)
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .height(50.dp),
            shape = RoundedCornerShape(25.dp)
        ) {
            Icon(Icons.Default.ExitToApp, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("CERRAR SESIÓN", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

// --- FUNCIÓN REUTILIZABLE (COMPONENTE) ---
// Este componente dibuja cada "botón" del menú. Recibe el ícono que quieres mostrar y el título.
@Composable
fun ProfileMenuOption(icon: ImageVector, title: String) {
    // Card crea un contenedor que parece una "tarjeta" (suele tener una ligera sombra por defecto)
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp), // Tarjeta con bordes redondeados
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp) // Separación entre tarjetas
    ) {
        Row(
            modifier = Modifier.padding(16.dp), // Espacio interior de la tarjeta
            verticalAlignment = Alignment.CenterVertically // Centra el ícono y el texto a la misma altura
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF00BCD4)) // Ícono color Cyan
            Spacer(modifier = Modifier.width(16.dp)) // Espacio entre ícono y texto
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium) // Texto de la opción
        }
    }
}