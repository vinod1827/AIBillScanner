package com.example.aibillscanner.domain.parser

import com.example.aibillscanner.data.entities.LineItem
import com.example.aibillscanner.data.entities.Receipt
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.regex.Pattern

object ReceiptParser {

    private val priceRegex = Pattern.compile("(\\d+\\.\\d{2})")
    private val dateRegex = Pattern.compile("(\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4})")

    fun parse(rawText: String): Receipt {
        val lines = rawText.lines().filter { it.isNotBlank() }
        
        val merchantName = lines.firstOrNull() ?: "Unknown Merchant"
        val date = extractDate(rawText)
        val lineItems = extractLineItems(lines)
        val totalAmount = extractTotal(rawText) ?: lineItems.sumOf { it.price }
        val tax = totalAmount * 0.08 // Default 8% tax if not found
        
        val category = categorize(merchantName, lineItems)
        val isSuspicious = detectSuspicious(merchantName, totalAmount, date)

        return Receipt(
            date = date,
            merchantName = merchantName,
            lineItems = lineItems,
            tax = tax,
            totalAmount = totalAmount,
            category = category,
            isSuspicious = isSuspicious
        )
    }

    private fun extractDate(text: String): Long {
        val matcher = dateRegex.matcher(text)
        if (matcher.find()) {
            val dateStr = matcher.group(1)
            val formats = listOf("MM/dd/yyyy", "dd/MM/yyyy", "MM-dd-yyyy", "yyyy/MM/dd")
            for (format in formats) {
                try {
                    val sdf = SimpleDateFormat(format, Locale.US)
                    return sdf.parse(dateStr)?.time ?: System.currentTimeMillis()
                } catch (e: Exception) { /* ignore */ }
            }
        }
        return System.currentTimeMillis()
    }

    private fun extractLineItems(lines: List<String>): List<LineItem> {
        val items = mutableListOf<LineItem>()
        // Skip first line (merchant) and look for lines with prices
        for (i in 1 until lines.size) {
            val line = lines[i]
            val matcher = priceRegex.matcher(line)
            if (matcher.find()) {
                val price = matcher.group(1).toDoubleOrNull() ?: 0.0
                val name = line.replace(matcher.group(1), "").trim()
                if (name.isNotEmpty() && !name.contains("TOTAL", ignoreCase = true)) {
                    items.add(LineItem(name = name, price = price))
                }
            }
        }
        return items
    }

    private fun extractTotal(text: String): Double? {
        val totalKeywords = listOf("TOTAL", "AMOUNT DUE", "BALANCE")
        val lines = text.lines()
        for (line in lines.reversed()) {
            if (totalKeywords.any { line.contains(it, ignoreCase = true) }) {
                val matcher = priceRegex.matcher(line)
                if (matcher.find()) {
                    return matcher.group(1).toDoubleOrNull()
                }
            }
        }
        return null
    }

    private fun categorize(merchant: String, items: List<LineItem>): String {
        val combined = (merchant + items.joinToString { it.name }).uppercase()
        return when {
            combined.contains("BURGER") || combined.contains("CAFE") || combined.contains("RESTAURANT") || combined.contains("FOOD") -> "Dining"
            combined.contains("UBER") || combined.contains("LYFT") || combined.contains("GAS") || combined.contains("FLIGHT") -> "Travel"
            combined.contains("WALMART") || combined.contains("TARGET") || combined.contains("GROCERY") -> "Groceries"
            else -> "General"
        }
    }

    private fun detectSuspicious(merchant: String, total: Double, date: Long): Boolean {
        val now = System.currentTimeMillis()
        val calendar = Calendar.getInstance()
        
        // Future date
        if (date > now + 86400000) return true
        
        // Very old date (e.g., > 2 years)
        calendar.add(Calendar.YEAR, -2)
        if (date < calendar.timeInMillis) return true
        
        // Unusually high total
        if (total > 1000.0) return true
        
        // Missing merchant
        if (merchant.isBlank() || merchant == "Unknown Merchant") return true
        
        return false
    }
}
