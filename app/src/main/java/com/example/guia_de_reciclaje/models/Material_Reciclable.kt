package com.example.guia_de_reciclaje.models

data class MaterialReciclable(
    val id: String,
    val nombre: String,
    val categoria_id: String,
    val descripcion: String,
    val como_reciclar: String,
    val imagen_url: String?,
    val puntos: String,
    val tiempo_descomposicion: String
)