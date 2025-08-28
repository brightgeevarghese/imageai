package com.example.imageai.core.ai

import android.graphics.Bitmap
import com.google.firebase.ai.type.ImagenGenerationResponse
import com.google.firebase.ai.type.ImagenInlineImage

interface ImagenRepository {
    suspend fun generateImage(prompt: String): Bitmap
}