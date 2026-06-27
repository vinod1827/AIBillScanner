package com.example.aibillscanner.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Route : NavKey {
    @Serializable
    data object Dashboard : Route

    @Serializable
    data object Scan : Route

    @Serializable
    data class ReceiptDetail(val receiptId: Long) : Route
}
