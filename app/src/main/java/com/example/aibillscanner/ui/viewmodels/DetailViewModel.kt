package com.example.aibillscanner.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibillscanner.data.entities.Receipt
import com.example.aibillscanner.data.local.ReceiptDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val receiptDao: ReceiptDao,
    private val receiptId: Long
) : ViewModel() {

    private val _receipt = MutableStateFlow<Receipt?>(null)
    val receipt: StateFlow<Receipt?> = _receipt.asStateFlow()

    init {
        viewModelScope.launch {
            _receipt.value = receiptDao.getReceiptById(receiptId)
        }
    }
}
