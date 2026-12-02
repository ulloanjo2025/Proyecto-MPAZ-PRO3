// Desarrollado por: Camilo Alarcón (ui/components)
package cl.duoc.mpazest3.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Control de reproducción/detención de instrucciones por audio para soporte lúdico.
@Composable
fun AudioPlayerButton(
    audioText: String,
    currentlyPlayingText: String?,
    onPlayAudio: () -> Unit,
    onStopAudio: () -> Unit
) {
    val isSpeaking = currentlyPlayingText == audioText
    IconButton(
        onClick = if (isSpeaking) onStopAudio else onPlayAudio,
        modifier = Modifier.semantics {
            contentDescription = if (isSpeaking) "Detener lectura" else "Reproducir lectura"
        }
    ) {
        if (isSpeaking) {
            // Símbolo de detener dibujado con texto: no requiere el paquete de iconos extendidos.
            Text("■", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        } else {
            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null)
        }
    }
}
