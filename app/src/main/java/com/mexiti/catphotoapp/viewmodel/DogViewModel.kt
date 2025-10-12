package com.mexiti.catphotoapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.catphotoapp.model.CatPhoto
import com.mexiti.catphotoapp.network.DogApi
import kotlinx.coroutines.launch
import java.io.IOException

// Interfaz de estado para la UI
sealed interface CatUiState {
    data class Success(val photos: List<CatPhoto>) : CatUiState
    object Error : CatUiState
    object Loading : CatUiState
}

class DogViewModel : ViewModel() {
    var catUiState: CatUiState by mutableStateOf(CatUiState.Loading)
        private set

    init {
        getDogPhotos()
    }

    private fun getDogPhotos() {
        viewModelScope.launch {
            catUiState = try {
                // Llamada a la API de perros
                val response = DogApi.retrofitService.getPhotos()
                // Mapeamos las URLs a CatPhoto, agregando width y height por defecto
                val listResult = response.message.map { url ->
                    CatPhoto(
                        id = url,
                        url = url,
                        width = 0,  // valor por defecto
                        height = 0  // valor por defecto
                    )
                }
                CatUiState.Success(listResult)
            } catch (e: IOException) {
                CatUiState.Error
            }
        }
    }
}
