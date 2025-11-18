package com.example.guia_de_reciclaje.api

import com.example.guia_de_reciclaje.models.AuthResponse
import com.example.guia_de_reciclaje.models.LoginRequest
import com.example.guia_de_reciclaje.models.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("login.php")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("register.php")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
}