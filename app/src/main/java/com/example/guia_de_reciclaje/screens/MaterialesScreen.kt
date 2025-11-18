package com.example.guia_de_reciclaje.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.guia_de_reciclaje.models.MaterialInfo
import com.example.guia_de_reciclaje.viewmodels.TTSViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialesScreen(navController: NavHostController? = null) {
    val ttsViewModel: TTSViewModel = viewModel()
    val context = LocalContext.current

    val materiales = remember {
        listOf(
            MaterialInfo(
                id = 1, emoji = "♻️", titulo = "PLÁSTICOS",
                descripcion = "Botellas, envases, bolsas y contenedores",
                instrucciones = "Lava los envases y quita las etiquetas. Separa por tipos: PET (botellas transparentes), PEAD (envases opacos), PVC (tuberías), PS (poliestireno). Deposita en contenedor AMARILLO."
            ),
            MaterialInfo(
                id = 2, emoji = "🍶", titulo = "VIDRIOS",
                descripcion = "Botellas, frascos, tarros y envases de vidrio",
                instrucciones = "Lava y separa por colores: transparente, verde y ámbar. NO incluyas: cristales rotos, espejos, porcelana, pyrex o bombillas. Deposita en contenedor VERDE."
            ),
            MaterialInfo(
                id = 3, emoji = "📄", titulo = "PAPEL Y CARTÓN",
                descripcion = "Periódicos, revistas, cajas, folletos y papel de oficina",
                instrucciones = "Compacta las cajas para ahorrar espacio. Evita papeles sucios, con grasa, plastificados o con restos de comida. Quita grapas y clips metálicos. Deposita en contenedor AZUL."
            ),
            MaterialInfo(
                id = 4, emoji = "🥫", titulo = "METALES",
                descripcion = "Latas de aluminio, conservas, aerosoles, tapas y chapas",
                instrucciones = "Enjuaga las latas y aplástalas para ahorrar espacio. Separa aluminio (latas de refresco) del acero (latas de conservas). Los aerosoles deben estar completamente vacíos. Deposita en contenedor AMARILLO."
            ),
            MaterialInfo(
                id = 5, emoji = "🔋", titulo = "PILAS Y BATERÍAS",
                descripcion = "Pilas AA, AAA, de botón, baterías de litio y acumuladores",
                instrucciones = "NUNCA las tires a la basura común. Son altamente contaminantes. Llévalas a puntos de recolección especial: tiendas de electrónica, supermercados o centros de reciclaje."
            )
        )
    }

    var materialSeleccionado by remember { mutableStateOf(0) }
    var autoAvance by remember { mutableStateOf(true) }

    // Inicializar TTS
    LaunchedEffect(Unit) {
        ttsViewModel.initializeTTS(context)
    }

    // Carrusel automático
    LaunchedEffect(autoAvance) {
        while (true) {
            delay(15000)
            if (autoAvance) {
                materialSeleccionado = (materialSeleccionado + 1) % materiales.size

                if (ttsViewModel.ttsReady && !ttsViewModel.isSpeaking) {
                    val material = materiales[materialSeleccionado]
                    val texto = "${material.titulo}. ${material.descripcion}. ${material.instrucciones}"
                    ttsViewModel.speak(texto)
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Material ${materialSeleccionado + 1}/${materiales.size}",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2E7D32)
                ),
                navigationIcon = {
                    IconButton(onClick = { navController?.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver", tint = Color.White)
                    }
                }
            )
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = Color(0xFFF8F9FA)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {

                // INDICADORES
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    materiales.forEachIndexed { index, _ ->
                        Card(
                            modifier = Modifier
                                .size(12.dp)
                                .padding(3.dp),
                            shape = CircleShape,
                            colors = CardDefaults.cardColors(
                                containerColor = if (index == materialSeleccionado)
                                    Color(0xFF4CAF50) else Color(0xFFBDBDBD)
                            )
                        ) {}
                    }
                }

                // TARJETA PRINCIPAL
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .weight(1f),
                    elevation = CardDefaults.cardElevation(8.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        // ENCABEZADO
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                materiales[materialSeleccionado].emoji,
                                style = MaterialTheme.typography.displayLarge
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                materiales[materialSeleccionado].titulo,
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(0xFF2E7D32),
                                textAlign = TextAlign.Center
                            )

                            Text(
                                materiales[materialSeleccionado].descripcion,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF757575),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        // INSTRUCCIONES
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E8)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    "📋 INSTRUCCIONES:",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFF2E7D32),
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                Text(
                                    materiales[materialSeleccionado].instrucciones,
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.3
                                )
                            }
                        }

                        // ESTADO DE AUDIO
                        val estadoAudio = when {
                            ttsViewModel.isSpeaking -> "🔊 Reproduciendo audio..." to Color(0xFF4CAF50)
                            ttsViewModel.ttsReady -> "🔇 Audio listo - Toca 'ESCUCHAR AUDIO'" to Color(0xFF757575)
                            else -> "❌ Audio no disponible" to Color(0xFFF44336)
                        }

                        Text(
                            estadoAudio.first,
                            style = MaterialTheme.typography.bodySmall,
                            color = estadoAudio.second,
                            modifier = Modifier.padding(vertical = 8.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // CONTROLES MEJORADOS
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // BOTÓN DE AUDIO (MOVIDO AQUÍ)
                    when {
                        ttsViewModel.isSpeaking -> {
                            Button(
                                onClick = { ttsViewModel.stopSpeaking() },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFF6B6B)
                                )
                            ) {
                                Icon(Icons.Default.Stop, "Detener audio")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("DETENER AUDIO")
                            }
                        }
                        !ttsViewModel.ttsReady -> {
                            OutlinedButton(
                                onClick = { ttsViewModel.initializeTTS(context) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Info, "Activar audio")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("ACTIVAR AUDIO")
                            }
                        }
                        else -> {
                            Button(
                                onClick = {
                                    val material = materiales[materialSeleccionado]
                                    val texto = "${material.titulo}. ${material.descripcion}. ${material.instrucciones}"
                                    ttsViewModel.speak(texto)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF4CAF50)
                                )
                            ) {
                                Icon(Icons.Default.PlayArrow, "Escuchar audio")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("ESCUCHAR AUDIO")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // BOTÓN PAUSAR/REANUDAR CARRUSEL
                    OutlinedButton(
                        onClick = { autoAvance = !autoAvance },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = if (autoAvance) Color(0xFFF44336) else Color(0xFF4CAF50)
                        )
                    ) {
                        Text(if (autoAvance) "⏸️ PAUSAR CARRUSEL" else "▶️ REANUDAR CARRUSEL")
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // NAVEGACIÓN MANUAL (AHORA VISIBLE SIN PROBLEMAS)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = {
                                autoAvance = false
                                ttsViewModel.stopSpeaking()
                                materialSeleccionado = if (materialSeleccionado == 0)
                                    materiales.size - 1 else materialSeleccionado - 1
                            }
                        ) {
                            Text("◀ ANTERIOR")
                        }

                        Button(
                            onClick = {
                                autoAvance = false
                                ttsViewModel.stopSpeaking()
                                materialSeleccionado = (materialSeleccionado + 1) % materiales.size
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2196F3)
                            )
                        ) {
                            Text("SIGUIENTE ▶")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // INFORMACIÓN
                    Text(
                        if (autoAvance) "🔄 Carrusel automático • Cambio cada 15s" else "✋ Navegación manual",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF757575),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}