package com.example.imageai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.imageai.feature.imagegen.ui.ImageScreen
import com.example.imageai.ui.theme.ImageaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImageaiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ImageScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//@OptIn(PublicPreviewAPI::class)
//@Composable
//fun ImageScreen(modifier: Modifier = Modifier) {
//    Column(
//        modifier = modifier
//    ) {
//        val config = remember {
//            ImagenGenerationConfig (
//                numberOfImages = 1,
//                aspectRatio = ImagenAspectRatio.LANDSCAPE_16x9,
//                imageFormat = ImagenImageFormat.jpeg(compressionQuality = 100),
////            addWatermark = false
//            )
//        }
//
//    // Initialize the Gemini Developer API backend service
//    // For Vertex AI use Firebase.ai(backend = GenerativeBackend.vertexAI())
//        val model = remember {
//            Firebase.ai(backend = GenerativeBackend.googleAI()).imagenModel(
//                modelName = "imagen-3.0-generate-002",
//                generationConfig = config,
//                safetySettings = ImagenSafetySettings(
//                    safetyFilterLevel = ImagenSafetyFilterLevel.BLOCK_LOW_AND_ABOVE,
//                    personFilterLevel = ImagenPersonFilterLevel.ALLOW_ALL
//                )
//            )
//        }
//
//        val viewModel = viewModel<ImageViewModel>(
//            initializer = {
//                ImageViewModel(model)
//            }
//        )
//    //    val viewModel = viewModel<ImageViewModel>(
//    //        factory = viewModelFactory {
//    //            addInitializer(ImageViewModel::class) {
//    //                ImageViewModel(model)
//    //            }
//    //        }
//    //    )
//        val uiState by viewModel.uiState.collectAsState()
//        LaunchedEffect(Unit) {
//            viewModel.generateImage()
//        }
//        when {
//            uiState.isLoading -> {
//                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
//            }
//            uiState.image != null -> {
//    //            val image = uiState.image!!
//    //            Image(
//    //                bitmap = image.asImageBitmap(),
//    //                contentDescription = "Generated Image",
//    //                modifier = Modifier.fillMaxSize()
//    //            )
//                uiState.image?.let { image -> Image(image.asImageBitmap(), contentDescription = "Generated Image") }
//            }
//            uiState.error != null -> {
//                Text(text = "Error: ${uiState.error}")
//            }
//        }
//    }
//
//}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    ImageaiTheme {
//        ImageScreen("Android")
//    }
//}