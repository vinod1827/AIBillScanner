package com.example.aibillscanner.data.local

import androidx.room.TypeConverter
import com.example.aibillscanner.data.entities.LineItem
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    @TypeConverter
    fun fromLineItemList(value: List<LineItem>): String {
        return Json.encodeToString(value)
    }

    @TypeConverter
    fun toLineItemList(value: String): List<LineItem> {
        return Json.decodeFromString(value)
    }
}
