package com.example.guia_de_reciclaje.viewmodels

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.util.Locale

class TTSViewModel : ViewModel() {
    private var textToSpeech: TextToSpeech? = null
    var isSpeaking by mutableStateOf(false)
        private set
    var ttsReady by mutableStateOf(false)
        private set

    fun initializeTTS(context: Context) {
        Log.d("TTS_DEBUG", "🟡 Inicializando TTS...")

        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                Log.d("TTS_DEBUG", "✅ TTS inicializado exitosamente")

                // Probar varios idiomas
                val result = setSpanishLanguage()

                if (result == TextToSpeech.LANG_MISSING_DATA) {
                    Log.e("TTS_DEBUG", "❌ Idioma español no instalado")
                } else if (result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.e("TTS_DEBUG", "❌ Idioma español no soportado")
                    // Intentar con inglés como fallback
                    setEnglishLanguage()
                } else {
                    Log.d("TTS_DEBUG", "✅ Idioma español configurado")
                    ttsReady = true
                }

            } else {
                Log.e("TTS_DEBUG", "❌ Error al inicializar TTS: $status")
            }
        }
    }

    private fun setSpanishLanguage(): Int {
        return textToSpeech?.setLanguage(Locale("es", "ES")) ?: TextToSpeech.LANG_MISSING_DATA
    }

    private fun setEnglishLanguage(): Int {
        val result = textToSpeech?.setLanguage(Locale.US) ?: TextToSpeech.LANG_MISSING_DATA
        if (result == TextToSpeech.SUCCESS) {
            Log.d("TTS_DEBUG", "✅ Idioma inglés configurado como fallback")
            ttsReady = true
        }
        return result
    }

    fun speak(text: String) {
        if (!isSpeaking && ttsReady) {
            Log.d("TTS_DEBUG", "🔊 Reproduciendo: $text")
            textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
            isSpeaking = true

            // Simular que dejó de hablar después de un tiempo
            // (En una app real usaríamos UtteranceProgressListener)
            Thread {
                Thread.sleep(5000) // Esperar 5 segundos
                isSpeaking = false
                Log.d("TTS_DEBUG", "🔇 Terminó de hablar")
            }.start()

        } else if (!ttsReady) {
            Log.e("TTS_DEBUG", "❌ TTS no está listo")
        }
    }

    fun stopSpeaking() {
        textToSpeech?.stop()
        isSpeaking = false
        Log.d("TTS_DEBUG", "⏹️ TTS detenido")
    }

    override fun onCleared() {
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        Log.d("TTS_DEBUG", "🧹 TTS liberado")
        super.onCleared()
    }
}