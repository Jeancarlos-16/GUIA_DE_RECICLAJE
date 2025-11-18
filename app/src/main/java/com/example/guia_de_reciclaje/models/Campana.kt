package com.example.guia_de_reciclaje.models

data class Campana(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val fecha_inicio: String,
    val fecha_fin: String,
    val organizador: String,
    val ubicacion: String,
    val imagen_url: String?
)