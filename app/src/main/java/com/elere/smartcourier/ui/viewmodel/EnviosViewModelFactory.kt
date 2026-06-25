package com.elere.smartcourier.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.elere.smartcourier.data.repository.EnviosRepository

class EnviosViewModelFactory(
    private val repository: EnviosRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EnviosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return EnviosViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido")
    }
}