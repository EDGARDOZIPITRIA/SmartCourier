package com.elere.smartcourier.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elere.smartcourier.data.local.EnvioEntity
import com.elere.smartcourier.data.repository.EnviosRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EnviosViewModel(
    private val repository: EnviosRepository
) : ViewModel() {

    val envios = repository.obtenerEnvios()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarEnvio(envio: EnvioEntity) {
        viewModelScope.launch {
            repository.insertarEnvio(envio)
        }
    }
}