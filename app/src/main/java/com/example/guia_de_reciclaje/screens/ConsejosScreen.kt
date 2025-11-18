package com.example.guia_de_reciclaje.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsejosScreen(navController: NavHostController? = null) {

    var categoriaSeleccionada by remember { mutableStateOf<ConsejoCategoria?>(null) }

    val consejosPorCategoria = remember {
        listOf(
            ConsejoCategoria(
                emoji = "📋",
                titulo = "Los 10 Mandamientos del Reciclaje",
                consejos = listOf(
                    "1. 🧼 **LIMPIEZA ESENCIAL**: Enjuaga todos los envases antes de reciclarlos",
                    "2. 🗂️ **SEPARACIÓN CORRECTA**: No mezcles diferentes tipos de materiales",
                    "3. 📦 **COMPACTACIÓN**: Aplasta latas y cajas para ahorrar espacio",
                    "4. 🏷️ **ETIQUETAS**: Retira etiquetas de plástico de botellas de vidrio",
                    "5. 🔘 **TAPAS Y TAPONES**: Separa las tapas de los envases",
                    "6. 🚫 **NO CONTAMINAR**: Evita materiales sucios o con restos orgánicos",
                    "7. 🔍 **CONOCE LOS SÍMBOLOS**: Aprende los códigos de identificación",
                    "8. 🔄 **REDUCIR Y REUTILIZAR**: Antes de reciclar, piensa en reducir",
                    "9. 📍 **PUNTOS LIMPIOS**: Usa centros especializados para materiales complejos",
                    "10. 👨‍🏫 **EDUCA A OTROS**: Comparte tus conocimientos sobre reciclaje"
                ),
                color = Color(0xFF4CAF50),
                icono = "📜"
            ),
            ConsejoCategoria(
                emoji = "❌",
                titulo = "Errores Comunes al Reciclar",
                consejos = listOf(
                    "📄 **Papel sucio o engrasado** → No va al contenedor azul",
                    "🪟 **Vidrio plano o cristales** → No son iguales al vidrio de envases",
                    "🥛 **Briks muy sucios** → Lavar antes de reciclar",
                    "🛍️ **Plásticos de un solo uso** → Mejor evitar su consumo",
                    "🧸 **Juguetes de plástico** → No son envases, van a punto limpio",
                    "💨 **Aerosoles no vacíos** → Peligro de explosión",
                    "💡 **Bombillas y fluorescentes** → Contienen mercurio, punto limpio",
                    "🔋 **Pilas en contenedor general** → Altamente contaminantes"
                ),
                color = Color(0xFFF44336),
                icono = "⚠️"
            ),
            ConsejoCategoria(
                emoji = "🏠",
                titulo = "Organiza tu Casa para Reciclar",
                consejos = listOf(
                    "🗑️ **Sistema de cubos separados**: Uno para cada material principal",
                    "🚰 **Espacio bajo el fregadero**: Ideal para cubos pequeños",
                    "📦 **Estación de reciclaje**: Crea un área específica en la cocina",
                    "🎨 **Bolsas de diferentes colores**: Ayuda visual para la separación",
                    "🥫 **Compactador de latas**: Ahorra espacio significativamente",
                    "📐 **Contenedor plegable**: Para espacios pequeños",
                    "📅 **Organización semanal**: Establece día fijo para llevar al contenedor",
                    "👨‍👩‍👧‍👦 **Educación familiar**: Enseña a todos en casa el sistema"
                ),
                color = Color(0xFF2196F3),
                icono = "🛠️"
            ),
            ConsejoCategoria(
                emoji = "🌍",
                titulo = "Beneficios Ambientales",
                consejos = listOf(
                    "⚡ **Ahorro energético**: Reciclar aluminio ahorra 95% de energía",
                    "🌫️ **Reducción de CO2**: Cada tonelada de papel reciclado evita 900kg de CO2",
                    "💎 **Conservación recursos**: 1 tonelada de vidrio reciclado ahorra 1.2 toneladas de materia prima",
                    "💧 **Menos contaminación**: El reciclaje reduce la contaminación del agua en 35%",
                    "🌳 **Protección bosques**: Reciclar papel salva árboles y ecosistemas",
                    "🏭 **Menos vertederos**: Extiende la vida útil de los rellenos sanitarios",
                    "💼 **Economía circular**: Crea empleos verdes y sostenibles",
                    "🔮 **Futuro sostenible**: Garantiza recursos para las próximas generaciones"
                ),
                color = Color(0xFF9C27B0),
                icono = "✨"
            )
        )
    }

    // Si hay una categoría seleccionada, mostrar sus consejos
    if (categoriaSeleccionada != null) {
        DetalleConsejosScreen(
            categoria = categoriaSeleccionada!!,
            onBack = { categoriaSeleccionada = null }
        )
    } else {
        // Pantalla principal de categorías
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "Consejos de Reciclaje",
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // ENCABEZADO
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E8)),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                Icons.Default.Eco,
                                contentDescription = "Eco",
                                tint = Color(0xFF2E7D32),
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Mejora tus hábitos de reciclaje",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Elige una categoría para aprender más",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF757575)
                            )
                        }
                    }
                }

                // BOTONES DE CATEGORÍAS
                consejosPorCategoria.forEach { categoria ->
                    item {
                        Button(
                            onClick = { categoriaSeleccionada = categoria },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = categoria.color
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(vertical = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    categoria.emoji,
                                    style = MaterialTheme.typography.headlineMedium,
                                    modifier = Modifier.width(50.dp)
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(
                                    horizontalAlignment = Alignment.Start
                                ) {
                                    Text(
                                        categoria.titulo,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        "Toca para ver consejos",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                }
                            }
                        }
                    }
                }

                // PIE DE PÁGINA INFORMATIVO
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Lightbulb,
                                contentDescription = "Tip",
                                tint = Color(0xFFFF9800),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                "💡 Cada pequeño esfuerzo cuenta para un planeta más limpio",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF757575)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleConsejosScreen(categoria: ConsejoCategoria, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        categoria.titulo,
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = categoria.color
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver", tint = Color.White)
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // ENCABEZADO DE LA CATEGORÍA
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = categoria.color.copy(alpha = 0.1f)),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            categoria.emoji,
                            style = MaterialTheme.typography.displaySmall,
                            modifier = Modifier.width(60.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                categoria.titulo,
                                style = MaterialTheme.typography.titleLarge,
                                color = categoria.color,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "${categoria.consejos.size} consejos prácticos",
                                style = MaterialTheme.typography.bodyMedium,
                                color = categoria.color.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }

            // LISTA DE CONSEJOS
            categoria.consejos.forEach { consejo ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                "💡",
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.width(32.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = consejo,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF424242),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // ESPACIO AL FINAL
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    "✨ Sigue estos consejos para un mejor reciclaje",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF757575),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

data class ConsejoCategoria(
    val emoji: String,
    val titulo: String,
    val consejos: List<String>,
    val color: Color,
    val icono: String
)