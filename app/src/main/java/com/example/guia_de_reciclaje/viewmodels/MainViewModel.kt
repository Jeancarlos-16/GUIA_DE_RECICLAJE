package com.example.guia_de_reciclaje.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guia_de_reciclaje.models.Categoria  // ← AGREGA ESTE IMPORT
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _categorias = MutableStateFlow<List<Categoria>>(emptyList())
    val categorias: StateFlow<List<Categoria>> = _categorias.asStateFlow()

    // Método temporal con datos de prueba
    fun getCategorias() {
        _categorias.value = listOf(
            Categoria(1, "Plástico", "Materiales plásticos reciclables", "#FF5733"),
            Categoria(2, "Papel", "Papel y cartón", "#33FF57"),
            Categoria(3, "Vidrio", "Envases de vidrio", "#3357FF"),
            Categoria(4, "Metal", "Metales reciclables", "#F333FF")
        )
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
