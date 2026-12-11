package com.example.expensetracker

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class ExpenseTrackerApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val preferences = getSharedPreferences(
            "ExpenseTrackerSettings",
            MODE_PRIVATE
        )

        val savedTheme = preferences.getString("theme", "Light")

        AppCompatDelegate.setDefaultNightMode(
            if (savedTheme == "Dark") {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
        )
    }
}
