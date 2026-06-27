package com.example.aibillscanner.ui.viewmodels.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.aibillscanner.data.local.ReceiptDao
import com.example.aibillscanner.ui.viewmodels.ScanViewModel

class ScanViewModelFactory(private val receiptDao: ReceiptDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ScanViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ScanViewModel(receiptDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
