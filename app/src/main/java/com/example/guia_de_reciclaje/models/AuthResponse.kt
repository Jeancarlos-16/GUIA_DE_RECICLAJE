package com.example.guia_de_reciclaje.models

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val user: User? = null,
    val user_id: Int? = null
)

data class User(
    val id: Int,
    val username: String,
    val email: String
)
