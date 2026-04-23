package com.example.apphotel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Esta etiqueta oculta advertencias porque algunos elementos de diseño de Material 3 son nuevos ("experimentales")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController) { // Recibimos el "director de tráfico" para poder navegar

    // 1. DEFINICIÓN DE COLORES
    val backgroundColor = Color(0xFF00BCD4) // Cyan para el fondo
    val buttonColor = Color(0xFFE91E63) // Rosado para el botón principal

    // 2. VARIABLES DE ESTADO (STATE)
    // Usamos 'remember { mutableStateOf("") }' para que la app "recuerde"
    // lo que el usuario va escribiendo en cada cajita de texto.
    // Si no usamos esto, el texto no aparecería al teclear.
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // 3. CONTENEDOR PRINCIPAL
    // Column apila todos los elementos uno debajo del otro (verticalmente)
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa toda la pantalla disponible
            .background(backgroundColor) // Pinta el fondo de Cyan
            .padding(24.dp), // Deja un margen interior de 24 "píxeles" en todos los bordes
        horizontalAlignment = Alignment.CenterHorizontally // Centra todo el contenido horizontalmente
    ) {

        // --- BOTÓN DE VOLVER ---
        // Row coloca elementos uno al lado del otro (horizontalmente)
        Row(
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho
            horizontalArrangement = Arrangement.Start // Alinea el botón a la izquierda (inicio)
        ) {
            // IconButton es un botón transparente que solo contiene un ícono
            IconButton(onClick = { navController.popBackStack() }) { // popBackStack() es como darle "Atrás" en el celular
                Icon(
                    imageVector = Icons.Default.ArrowBack, // Ícono de flechita
                    contentDescription = "Volver",
                    tint = Color.White // Pinta el ícono de blanco
                )
            }
        }

        // Spacer crea un espacio vacío (un margen o salto de línea)
        Spacer(modifier = Modifier.height(16.dp))

        // --- TÍTULOS ---
        Text(
            text = "CREA TU CUENTA",
            color = Color.White,
            fontSize = 28.sp, // Tamaño de letra grande
            fontWeight = FontWeight.ExtraBold // Letra muy negrita
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Únete a Hotel Colonial",
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 32.dp) // Espacio extra solo abajo de este texto
        )

        // --- CAMPOS DE TEXTO (Formulario) ---
        // Aquí llamamos a nuestra función 'CustomTextField' que creamos más abajo
        // Le pasamos el valor actual (ej: name) y le decimos que se actualice cuando el usuario escriba (onValueChange)
        CustomTextField(value = name, onValueChange = { name = it }, placeholder = "Nombre Completo")
        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(value = email, onValueChange = { email = it }, placeholder = "Correo Electrónico")
        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(value = phone, onValueChange = { phone = it }, placeholder = "Teléfono")
        Spacer(modifier = Modifier.height(16.dp))

        // --- CAMPO DE CONTRASEÑA ---
        // Este no usa CustomTextField porque necesita ocultar los caracteres
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Contraseña", color = Color.Gray) },
            // ¡ESTO ES LA MAGIA PARA LA CONTRASEÑA! Convierte el texto en asteriscos o puntos
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White, // Fondo blanco cuando haces clic
                unfocusedContainerColor = Color.White, // Fondo blanco cuando no estás haciendo clic
                unfocusedBorderColor = Color.Transparent, // Sin bordes feos
                focusedBorderColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp) // Bordes redondeaditos
        )

        Spacer(modifier = Modifier.height(48.dp)) // Espacio grande antes del botón

        // --- BOTÓN REGISTRARSE ---
        Button(
            onClick = {
                // Navegamos a la pantalla "home" (Inicio)
                navController.navigate("home") {
                    // Y con esto le decimos: "Borra la pantalla 'login' del historial".
                    // Así, si el usuario presiona el botón físico de "Atrás" en su celular,
                    // no lo devolverá a la pantalla de login/registro si ya inició sesión.
                    popUpTo("login") { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor), // Le ponemos el color rosado
            modifier = Modifier
                .fillMaxWidth() // Botón ancho de lado a lado
                .height(50.dp), // Altura cómoda para tocar con el dedo
            shape = RoundedCornerShape(25.dp) // Bordes muy redondeados (forma de píldora)
        ) {
            Text("REGISTRARSE", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- TEXTO PARA IR AL LOGIN ---
        Text(
            text = "¿Ya tienes cuenta? Inicia sesión",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.clickable { // Esto hace que el texto reaccione como un botón
                navController.popBackStack() // Nos devuelve a la pantalla anterior (Login)
            }
        )
    }
}

// --- FUNCIÓN REUTILIZABLE (COMPONENTE) ---
// Creamos esta función extra para no tener que copiar y pegar este bloque de código 3 veces (para nombre, email y teléfono).
// Recibe 3 parámetros: el texto actual, la acción para actualizarlo, y el texto fantasma (placeholder).
@Composable
fun CustomTextField(value: String, onValueChange: (String) -> Unit, placeholder: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color.Gray) }, // El texto gris que dice qué hay que escribir
        modifier = Modifier.fillMaxWidth(), // Ancho completo
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White, // Fondo interior blanco
            unfocusedContainerColor = Color.White,
            unfocusedBorderColor = Color.Transparent, // Bordes invisibles para que luzca moderno
            focusedBorderColor = Color.Transparent
        ),
        shape = RoundedCornerShape(12.dp) // Esquinas redondeadas
    )
}