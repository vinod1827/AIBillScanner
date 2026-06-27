package com.example.aibillscanner.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibillscanner.data.entities.Receipt
import com.example.aibillscanner.data.local.ReceiptDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers

class DashboardViewModel(
    private val receiptDao: ReceiptDao
) : ViewModel() {

    val receipts: StateFlow<List<Receipt>> = receiptDao.getAllReceipts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun deleteReceipt(receipt: Receipt) {
        viewModelScope.launch(Dispatchers.IO) {
            receiptDao.deleteReceipt(receipt)
        }
    }
}
