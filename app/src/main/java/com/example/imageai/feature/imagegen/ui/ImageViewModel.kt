package com.example.imageai.feature.imagegen.ui

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.imageai.core.ai.ImagenRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class ImageViewModel (private val imagenRepository: ImagenRepository): ViewModel() {
    private val _uiState = MutableStateFlow(ImageUiState())
    val uiState = _uiState.asStateFlow()

    fun promptChanged(newPrompt: String) {
        _uiState.update{
            it.copy(prompt = newPrompt)
        }
    }

    fun generateImage() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                withContext(Dispatchers.IO) {
                    val response: Bitmap =
                        imagenRepository.generateImage(_uiState.value.prompt)
                    _uiState.update { it.copy(image = response, isLoading = false) }
                }
            } catch (e: CancellationException) {
                Log.d("ImageViewModel", "Image generation cancelled", e)
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }
}