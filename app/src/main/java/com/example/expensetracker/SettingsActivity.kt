package com.example.expensetracker


import android.content.Intent
import android.widget.Switch
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatDelegate

class SettingsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val spTheme = findViewById<Spinner>(R.id.spTheme)

        val preferences = getSharedPreferences("ExpenseTrackerSettings", MODE_PRIVATE)

        val themes = listOf("Light", "Dark", "System Default")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            themes
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spTheme.adapter = adapter

        val savedTheme = preferences.getString("theme", "System Default")
        spTheme.setSelection(themes.indexOf(savedTheme).coerceAtLeast(0))

        spTheme.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedTheme = themes[position]

                    preferences.edit()
                        .putString("theme", selectedTheme)
                        .apply()

                    AppCompatDelegate.setDefaultNightMode(
                        when (selectedTheme) {
                            "Light" -> AppCompatDelegate.MODE_NIGHT_NO
                            "Dark" -> AppCompatDelegate.MODE_NIGHT_YES
                            else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                        }
                    )
                }

                override fun onNothingSelected(
                    parent: android.widget.AdapterView<*>
                ) {}
            }

        // Notifications
        val switchNotifications =
            findViewById<Switch>(R.id.switchNotifications)

        val savedNotifications =
            preferences.getBoolean("notifications", true)

        switchNotifications.isChecked = savedNotifications

        switchNotifications.setOnCheckedChangeListener { _, isChecked ->

            preferences.edit()
                .putBoolean("notifications", isChecked)
                .apply()
        }

        // Currency
        val spCurrency = findViewById<Spinner>(R.id.spCurrency)

        val currencies = listOf(
            "NPR - Nepalese Rupee",
            "USD - US Dollar",
            "EUR - Euro",
            "GBP - British Pound",
            "INR - Indian Rupee"
        )

        val currencyAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            currencies
        )

        currencyAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spCurrency.adapter = currencyAdapter

        val savedCurrency = preferences.getString("currency", currencies[0])
        val currencyPosition = currencies.indexOf(savedCurrency).coerceAtLeast(0)

        spCurrency.setSelection(currencyPosition, false)

        spCurrency.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    preferences.edit()
                        .putString("currency", currencies[position])
                        .apply()
                }

                override fun onNothingSelected(
                    parent: android.widget.AdapterView<*>
                ) {}
            }

        val btnChangePassword =
            findViewById<Button>(R.id.btnChangePassword)

        btnChangePassword.setOnClickListener {
            startActivity(
                Intent(this, ChangePasswordActivity::class.java)
            )
        }


    }
}
