package com.example.guardianesbosquev1.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color // ¡Importación necesaria!

// =================================================================
// 🌳 NUEVA PALETA DE COLORES - INSPIRADA EN EL BOSQUE
// =================================================================

// Colores para el esquema CLARO
val ForestGreen = Color(0xFF006400)      // Verde Bosque Profundo (Primary)
val EarthGreen = Color(0xFF38761D)       // Verde Oliva (Secondary)
val MintLight = Color(0xFF90EE90)        // Verde Menta (Tertiary)
val CreamBackground = Color(0xFFF0FFF0)  // Fondo Blanco roto (Background)
val OnForest = Color.White               // Texto sobre Primary

// Colores para el esquema OSCURO
val DarkGreenDominant = Color(0xFF3D953C)  // Verde Brillante Oscuro (Primary)
val SageMuted = Color(0xFFA5D6A7)          // Salvia Muteado (Secondary)
val OliveDark = Color(0xFF6B8E23)          // Verde Oliva Oscuro (Tertiary)
val DarkBackground = Color(0xFF1E211E)     // Fondo Casi Negro (Background)


private val DarkColorScheme = darkColorScheme(
    primary = DarkGreenDominant,          // Verde principal para TopBar, botones.
    secondary = SageMuted,                // Verde secundario para acentos.
    tertiary = OliveDark,                 // Acentos en widgets.
    background = DarkBackground,          // Fondo de la aplicación.
    surface = Color(0xFF2E312E),          // Superficie de Cards o Contenedores.
    onPrimary = Color.Black,              // Texto sobre Primary (mejor contraste).
    onSecondary = Color.Black,            // Texto sobre Secondary.
    onBackground = Color.White            // Texto sobre Background.
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,                // Verde principal para TopBar, botones.
    secondary = EarthGreen,               // Verde secundario para acentos.
    tertiary = MintLight,                 // Acentos en widgets.
    background = CreamBackground,         // Fondo de la aplicación (suave).
    surface = Color.White,                // Superficie de Cards o Contenedores.
    onPrimary = OnForest,                 // Texto sobre Primary.
    onSecondary = Color.White,            // Texto sobre Secondary (mejor contraste).
    onBackground = Color.Black            // Texto sobre Background.
)

@Composable
fun GuardianesBosquev1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Nota: Necesitas definir 'Typography' en un archivo separado si no existe.
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Asegúrate de que esta variable exista en Typography.kt
        content = content
    )
}