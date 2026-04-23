package com.example.apphotel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    // --- 1. VARIABLES DE ESTADO Y COLORES ---
    // 'searchQuery' guarda lo que el usuario escribe en la barra de búsqueda.
    var searchQuery by remember { mutableStateOf("") }
    val backgroundColor = Color(0xFFF5F5F5) // Gris claro para el fondo
    val cyanColor = Color(0xFF00BCD4)       // Color principal del hotel

    // --- 2. SCAFFOLD (La estructura principal) ---
    // El Scaffold es un contenedor especial que "sabe" dónde poner cosas comunes
    // como barras superiores (TopBar), inferiores (BottomBar) o botones flotantes.
    Scaffold(
        bottomBar = {
            // NavigationBar es la barra blanca que va pegada abajo en la pantalla
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp // Le da una pequeña sombra para que resalte
            ) {
                // --- PESTAÑA 1: INICIO ---
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") },
                    selected = true, // Le decimos que esta es la pestaña actual (activa)
                    onClick = { /* Aquí no hacemos nada porque ya estamos en Inicio */ },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = cyanColor, // Ícono cyan si está seleccionada
                        selectedTextColor = cyanColor, // Texto cyan si está seleccionada
                        indicatorColor = Color(0xFFE0F7FA) // El circulito o fondo clarito detrás del ícono
                    )
                )
                // --- PESTAÑA 2: RESERVAS ---
                NavigationBarItem(
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Reservas") },
                    label = { Text("Reservas") },
                    selected = false, // No está activa
                    onClick = { /* Aquí navegaremos a la pantalla de reservas en el futuro */ }
                )
                // --- PESTAÑA 3: LUGARES ---
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Place, contentDescription = "Lugares") },
                    label = { Text("Lugares") },
                    selected = false, // No está activa
                    onClick = { /* Aquí navegaremos a la pantalla de lugares/turismo */ }
                )
            }
        }
    ) { paddingValues ->
        // IMPORTANTE: El Scaffold nos entrega 'paddingValues'. Son los márgenes exactos
        // que ocupa la barra inferior. Debemos aplicarlos a nuestro contenido para que
        // la barra no tape el texto que quede hasta abajo.

        // --- 3. CONTENIDO PRINCIPAL DE LA PANTALLA ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(paddingValues) // Aplicamos los márgenes del Scaffold aquí
        ) {

            // --- SECCIÓN A: CABECERA (Header) ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = cyanColor,
                        // Redondeamos solo las esquinas inferiores para un diseño moderno
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(start = 24.dp, end = 24.dp, top = 48.dp, bottom = 24.dp)
            ) {
                Column {
                    // Row para alinear los textos de saludo a la izquierda y la foto a la derecha
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween, // Separa los elementos a los extremos
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Hola", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text("¿Qué estás buscando?", color = Color.White, fontSize = 16.sp)
                        }

                        // Botón con ícono de persona que nos lleva al perfil
                        IconButton(
                            onClick = { navController.navigate("profile") },
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color.White.copy(alpha = 0.2f), CircleShape) // Fondo blanco semitransparente
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Perfil", tint = Color.White)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // --- BARRA DE BÚSQUEDA ---
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Buscar habitación...", color = Color.Gray) },
                        leadingIcon = { // Ícono de lupa dentro del campo de texto, a la izquierda (leading)
                            Icon(Icons.Default.Search, contentDescription = "Buscar", tint = Color.Gray)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                }
            }

            // --- SECCIÓN B: FILA DE SERVICIOS (Desplazamiento Horizontal) ---
            Text(
                text = "Servicios Populares",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 16.dp)
            )

            // LazyRow es una lista "perezosa" que se mueve de izquierda a derecha.
            // Es perezosa porque solo dibuja en memoria los elementos que se ven en pantalla,
            // ahorrando muchísima batería y memoria.
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp), // Margen a los lados de la lista
                horizontalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre cada tarjeta de servicio
            ) {
                // Le decimos que dibuje 5 tarjetas (como ejemplo temporal)
                items(5) {
                    ServiceCard() // Llamamos al componente que dibuja cada tarjetita
                }
            }

            // --- SECCIÓN C: LISTA DE HABITACIONES (Desplazamiento Vertical) ---
            Text(
                text = "Nuestras Habitaciones",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 16.dp)
            )

            // LazyColumn es igual al LazyRow, pero se mueve de arriba hacia abajo.
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp), // Espacio entre cada tarjeta de habitación
                modifier = Modifier.fillMaxSize() // Ocupa todo el resto del espacio disponible hacia abajo
            ) {
                // Le decimos que dibuje 4 habitaciones de prueba
                items(4) {
                    RoomCard()
                }
            }
        }
    }
}

// --- COMPONENTE: TARJETA DE SERVICIO ---
@Composable
fun ServiceCard() {
    // Card pequeña cuadrada para los servicios
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.size(80.dp) // Tamaño cuadrado exacto
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center // Centra el emoji y el texto en medio de la tarjeta
        ) {
            Text("🏊", fontSize = 28.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Piscina", fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}

// --- COMPONENTE: TARJETA DE HABITACIÓN ---
@Composable
fun RoomCard() {
    // Card ancha para mostrar la información de las habitaciones
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho permitido
    ) {
        // Row porque la imagen va a la izquierda y los textos a la derecha
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {

            // Simula la foto de la habitación
            Box(
                modifier = Modifier
                    .size(80.dp) // Imagen cuadrada
                    .clip(RoundedCornerShape(12.dp)) // Esquinas de la imagen un poco redondeadas
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Información de texto
            // El weight(1f) hace que esta columna tome todo el espacio restante empujando hacia la derecha
            Column(modifier = Modifier.weight(1f)) {
                Text("Habitación Doble", fontSize = 16.sp, fontWeight = FontWeight.Bold)

                // Row chiquito para alinear la estrellita con el texto de la calificación
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                    Text(" 4.8 (120 reseñas)", fontSize = 12.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text("$150.000 / noche", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00BCD4))
            }
        }
    }
}