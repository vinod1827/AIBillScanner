package com.example.aibillscanner.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "receipts")
@Serializable
data class Receipt(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long,
    val merchantName: String,
    val lineItems: List<LineItem>,
    val tax: Double,
    val totalAmount: Double,
    val category: String,
    val isSuspicious: Boolean = false
)
