package com.example.aibillscanner.ui.viewmodels.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.aibillscanner.data.local.ReceiptDao
import com.example.aibillscanner.ui.viewmodels.DetailViewModel

class DetailViewModelFactory(
    private val receiptDao: ReceiptDao,
    private val receiptId: Long
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DetailViewModel(receiptDao, receiptId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
