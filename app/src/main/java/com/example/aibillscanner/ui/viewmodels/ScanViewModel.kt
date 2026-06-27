package com.example.aibillscanner.ui.viewmodels

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import android.net.Uri
import androidx.camera.core.ImageProxy
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibillscanner.data.local.ReceiptDao
import com.example.aibillscanner.domain.parser.ReceiptParser
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Locale

class ScanViewModel(
    private val receiptDao: ReceiptDao
) : ViewModel() {

    private val _scanState = MutableStateFlow<ScanState>(ScanState.Idle)
    val scanState: StateFlow<ScanState> = _scanState.asStateFlow()

    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    fun processCapturedImage(imageProxy: ImageProxy, context: Context) {
        _scanState.value = ScanState.Processing
        
        val bitmap = imageProxy.toBitmap()
        imageProxy.close()

        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Save image locally
                val file = saveBitmapToFile(bitmap, context)
                Log.d("ScanViewModel", "Image saved to: ${file.absolutePath}")

                // Perform OCR
                val inputImage = InputImage.fromBitmap(bitmap, 0)
                val visionText = recognizer.process(inputImage).await()
                
                Log.d("ScanViewModel", "OCR Success: ${visionText.text}")
                
                // Parse OCR text
                val receipt = ReceiptParser.parse(visionText.text)
                
                // Save to DB
                val id = receiptDao.insertReceipt(receipt)
                _scanState.value = ScanState.Success(id)
            } catch (e: Exception) {
                Log.e("ScanViewModel", "Processing error", e)
                _scanState.value = ScanState.Error("Processing error: ${e.message}")
            }
        }
    }

    fun processImportedImage(uri: Uri, context: Context) {
        _scanState.value = ScanState.Processing

        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Perform OCR
                val inputImage = InputImage.fromFilePath(context, uri)
                val visionText = recognizer.process(inputImage).await()

                Log.d("ScanViewModel", "OCR Success: ${visionText.text}")

                // Parse OCR text
                val receipt = ReceiptParser.parse(visionText.text)

                // Save to DB
                val id = receiptDao.insertReceipt(receipt)
                _scanState.value = ScanState.Success(id)
            } catch (e: Exception) {
                Log.e("ScanViewModel", "Import processing error", e)
                _scanState.value = ScanState.Error("Import error: ${e.message}")
            }
        }
    }

    private fun saveBitmapToFile(bitmap: Bitmap, context: Context): File {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(System.currentTimeMillis())
        val name = "RECEIPT_$timestamp.jpg"
        val file = File(context.getExternalFilesDir(null), name)
        
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }
        return file
    }

    sealed interface ScanState {
        data object Idle : ScanState
        data object Processing : ScanState
        data class Success(val receiptId: Long) : ScanState
        data class Error(val message: String) : ScanState
    }
}
