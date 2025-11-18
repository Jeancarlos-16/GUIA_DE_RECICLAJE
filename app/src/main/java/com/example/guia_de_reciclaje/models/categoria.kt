package com.example.guia_de_reciclaje.models

data class Categoria(
    val id: Int,
    val nombre: String,
    val descripcion: String? = null,
    val color: String? = null
)