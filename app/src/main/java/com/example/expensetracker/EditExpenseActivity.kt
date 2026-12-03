package com.example.expensetracker

import android.app.Activity
import android.os.Bundle
import android.widget.*

class EditExpenseActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_expense)

        val title = findViewById<EditText>(R.id.etExpenseTitle)
        val amount = findViewById<EditText>(R.id.etExpenseAmount)
        val category = findViewById<Spinner>(R.id.spExpenseCategory)
        val dateButton = findViewById<Button>(R.id.btnSelectDate)
        val description = findViewById<EditText>(R.id.etExpenseDescription)
        val saveButton = findViewById<Button>(R.id.btnSaveExpense)

        // Load existing expense data
        title.setText(intent.getStringExtra("title"))
        amount.setText(intent.getStringExtra("amount"))
        description.setText(intent.getStringExtra("description"))

        val categories = listOf(
            "Food", "Transport", "Shopping",
            "Bills", "Entertainment", "Health", "Other"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        category.adapter = adapter

        val existingCategory = intent.getStringExtra("category")
        val categoryPosition = categories.indexOf(existingCategory)

        if (categoryPosition >= 0) {
            category.setSelection(categoryPosition)
        }

        var selectedDate = intent.getStringExtra("date") ?: ""
        dateButton.text = selectedDate

        saveButton.text = "Update Expense"

        saveButton.setOnClickListener {
            val updatedTitle = title.text.toString().trim()
            val updatedAmount = amount.text.toString().trim()

            when {
                updatedTitle.isEmpty() -> {
                    title.error = "Enter expense title"
                }

                updatedAmount.toBigDecimalOrNull() == null ||
                        updatedAmount.toBigDecimal() <= java.math.BigDecimal.ZERO -> {
                    amount.error = "Enter a valid amount"
                }

                else -> {
                    val result = intent.apply {
                        putExtra("title", updatedTitle)
                        putExtra("amount", updatedAmount)
                        putExtra("category", category.selectedItem.toString())
                        putExtra("date", selectedDate)
                        putExtra("description", description.text.toString())
                    }

                    setResult(RESULT_OK, result)
                    finish()
                }
            }
        }
    }
}