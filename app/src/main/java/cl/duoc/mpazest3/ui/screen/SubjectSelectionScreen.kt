// Desarrollado por: Sebastián Maquera (ui/screen)
package cl.duoc.mpazest3.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mpazest3.model.Subject

@Composable
fun SubjectSelectionScreen(
    subjects: List<Subject>,
    attemptsPerSubject: Map<String, Int>,
    availableSubjectIds: Set<String>,
    weatherText: String?,
    onSubjectSelect: (Subject) -> Unit,
    onLogout: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF4F9FC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Cabecera Infantil
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "¡Hola, explorador! 👋",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "¿Qué vamos a descubrir hoy?",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    // Dato de la API externa de clima (solo aparece si hay conexión)
                    if (!weatherText.isNullOrBlank()) {
                        Text(
                            text = weatherText,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF00A8E8)
                        )
                    }
                }

                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B6B)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Salir", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Banner de bienvenida: presenta las asignaturas como misiones de aprendizaje.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFF006F9F), Color(0xFF007BAE))
                        ),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "🚀 Misión de hoy",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Elige una asignatura y empieza a aprender jugando.",
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }
                    Text(text = "⭐", fontSize = 32.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Lista de Asignaturas
            LazyColumn {
                items(subjects) { subject ->
                    val attemptsDone = attemptsPerSubject[subject.title] ?: 0
                    val isCompleted = attemptsDone >= 2

                    // Solo se puede entrar si UTP autorizó al menos un OA de la asignatura
                    val hasContent = subject.id in availableSubjectIds
                    val isLocked = isCompleted || !hasContent

                    // Icono y color temático por asignatura
                    val (emoji, cardAccent) = when (subject.title) {
                        "Matemática" -> Pair("🧮", Color(0xFF00A8E8))
                        "Lenguaje y Comunicación" -> Pair("📚", Color(0xFFFF7F3F))
                        "Ciencias Naturales" -> Pair("🔬", Color(0xFF06D6A0))
                        else -> Pair("🗺️", Color(0xFFEF476F))
                    }

                    Card(
                        onClick = { if (!isLocked) onSubjectSelect(subject) },
                        enabled = !isLocked,
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isLocked) Color(0xFFE2E8F0) else cardAccent.copy(alpha = 0.10f)
                        ),
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isLocked) Color(0xFFCBD5E1) else cardAccent.copy(alpha = 0.35f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isLocked) 1.dp else 4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .alpha(if (isLocked) 0.65f else 1.0f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Avatar con Emoji de la Asignatura
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(cardAccent.copy(alpha = 0.15f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = emoji, fontSize = 28.sp)
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = subject.title,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = subject.description,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                // Badge de Intentos (Chip)
                                Surface(
                                    color = if (isCompleted) MaterialTheme.colorScheme.error.copy(alpha = 0.1f) else cardAccent.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = if (!hasContent) {
                                            "⏳ Esperando autorización de UTP"
                                        } else if (isCompleted) {
                                            "🔒 Intentos agotados (2/2)"
                                        } else {
                                            "⭐ Intentos realizados: $attemptsDone/2"
                                        },
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCompleted) MaterialTheme.colorScheme.error else cardAccent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            if (isLocked) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = "Bloqueado",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
