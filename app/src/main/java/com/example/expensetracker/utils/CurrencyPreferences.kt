package com.example.expensetracker.utils

import android.content.Context

object CurrencyPreferences {

    fun getCurrencyCode(context: Context): String {
        val preferences = context.getSharedPreferences(
            "ExpenseTrackerSettings",
            Context.MODE_PRIVATE
        )

        val selectedCurrency = preferences.getString(
            "currency",
            "NPR - Nepalese Rupee"
        ) ?: "NPR - Nepalese Rupee"

        return selectedCurrency.substringBefore(" - ")
    }
}