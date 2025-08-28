package com.example.imageai.feature.imagegen.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.imageai.core.di.ServiceLocator
import com.google.firebase.ai.type.PublicPreviewAPI

@OptIn(PublicPreviewAPI::class)
@Composable
fun ImageScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {

        val context = LocalContext.current
        val viewModel = viewModel<ImageViewModel>(
            initializer = {
                ImageViewModel(ServiceLocator.getImagenRepository())
            }
        )
        val uiState by viewModel.uiState.collectAsState()
        OutlinedTextField(
            value = uiState.prompt,
            onValueChange = { viewModel.promptChanged(it) },
            label = { Text("Prompt") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { viewModel.generateImage() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Image")
        }
        when {
            uiState.isLoading -> {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
            uiState.image != null -> {
                //            val image = uiState.image!!
                //            Image(
                //                bitmap = image.asImageBitmap(),
                //                contentDescription = "Generated Image",
                //                modifier = Modifier.fillMaxSize()
                //            )
                uiState.image?.let { image -> Image(image.asImageBitmap(), contentDescription = "Generated Image") }
            }
            uiState.error != null -> {
                Text(text = "Error: ${uiState.error}")
            }
        }
    }

}