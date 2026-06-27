package com.example.aibillscanner

import android.app.Application
import androidx.room.Room
import com.example.aibillscanner.data.local.AppDatabase

class AIBillScannerApp : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "receipt_database"
        ).build()
    }
}
