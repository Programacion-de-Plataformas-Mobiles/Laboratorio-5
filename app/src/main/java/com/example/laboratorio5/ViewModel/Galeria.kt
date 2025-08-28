package com.example.laboratorio5.ViewModel

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.laboratorio5.Data.ItemFoto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class Galeria : ViewModel() {

    private val _fotosSeleccionadas = MutableStateFlow<List<ItemFoto>>(emptyList())
    val fotosSeleccionadas: StateFlow<List<ItemFoto>> = _fotosSeleccionadas.asStateFlow()

    fun agregarFoto(uri: Uri, nombreSugerido: String = "Foto") {
        val nombreArchivo = uri.lastPathSegment?.substringAfterLast('/')?.substringBeforeLast(".") ?: nombreSugerido
        _fotosSeleccionadas.update { listaActual ->
            if (listaActual.any { it.uri == uri }) {
                listaActual
            } else {
                listaActual + ItemFoto(uri, nombreArchivo)
            }
        }
    }
}