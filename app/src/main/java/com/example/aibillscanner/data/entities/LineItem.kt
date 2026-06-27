package com.example.aibillscanner.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class LineItem(
    val name: String,
    val price: Double,
    val quantity: Int = 1
)
