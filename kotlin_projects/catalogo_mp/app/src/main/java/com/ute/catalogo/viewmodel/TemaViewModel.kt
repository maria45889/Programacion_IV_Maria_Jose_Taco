package com.ute.catalogo.viewmodel

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private val Context.temaDataStore by preferencesDataStore(name = "preferencias_tema")

class TemaViewModel(application: Application) : AndroidViewModel(application) {
    private val claveOscuro = booleanPreferencesKey("modo_oscuro")
    val modoOscuro: StateFlow<Boolean> = application.temaDataStore.data
        .map { preferencias -> preferencias[claveOscuro] ?: false }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun toggleTema() {
        viewModelScope.launch {
            getApplication<Application>().temaDataStore.edit { preferencias ->
                preferencias[claveOscuro] = !(modoOscuro.value)
            }
        }
    }
}
