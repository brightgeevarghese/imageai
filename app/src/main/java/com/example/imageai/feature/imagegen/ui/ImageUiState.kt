package com.example.imageai.feature.imagegen.ui

import android.graphics.Bitmap
import com.google.firebase.ai.type.ImagenGenerationResponse

data class ImageUiState(
    val prompt: String = "",
    val image: Bitmap? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
