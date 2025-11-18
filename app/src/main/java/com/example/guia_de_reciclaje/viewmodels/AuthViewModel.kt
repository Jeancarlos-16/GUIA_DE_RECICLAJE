package com.example.guia_de_reciclaje.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guia_de_reciclaje.api.ApiClient
import com.example.guia_de_reciclaje.models.LoginRequest
import com.example.guia_de_reciclaje.models.RegisterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    // ✅ CONEXIÓN REAL CON TU API
    private val apiService = ApiClient.getApiService()

    fun loginUser(username: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                println("🔵 CONECTANDO CON API REAL...")
                val response = apiService.login(LoginRequest(username, password))

                if (response.isSuccessful && response.body()?.success == true) {
                    println("✅ LOGIN EXITOSO CON API REAL")
                    _isAuthenticated.value = true
                    onSuccess()
                } else {
                    val errorMsg = response.body()?.message ?: "Usuario o contraseña incorrectos"
                    println("❌ ERROR API: $errorMsg")
                    _errorMessage.value = errorMsg
                    onError(errorMsg)
                }
            } catch (e: Exception) {
                val errorMsg = "Error de conexión: ${e.message}"
                println("❌ ERROR CONEXIÓN: $errorMsg")
                _errorMessage.value = errorMsg
                onError(errorMsg)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun registerUser(username: String, email: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                println("🔵 REGISTRANDO EN API REAL...")
                val response = apiService.register(RegisterRequest(username, email, password))

                if (response.isSuccessful && response.body()?.success == true) {
                    println("✅ REGISTRO EXITOSO EN API REAL")
                    onSuccess()
                } else {
                    val errorMsg = response.body()?.message ?: "Error en el registro"
                    println("❌ ERROR REGISTRO: $errorMsg")
                    _errorMessage.value = errorMsg
                    onError(errorMsg)
                }
            } catch (e: Exception) {
                val errorMsg = "Error de conexión: ${e.message}"
                println("❌ ERROR CONEXIÓN: $errorMsg")
                _errorMessage.value = errorMsg
                onError(errorMsg)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setErrorMessage(message: String) {
        _errorMessage.value = message
    }

    fun logout() {
        _isAuthenticated.value = false
        _errorMessage.value = null
    }

    fun clearError() {
        _errorMessage.value = null
    }
}