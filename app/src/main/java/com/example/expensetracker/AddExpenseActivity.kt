package com.example.expensetracker

import android.app.Activity
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import java.util.Calendar

class AddExpenseActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val title = findViewById<EditText>(R.id.etExpenseTitle)
        val amount = findViewById<EditText>(R.id.etExpenseAmount)
        val category = findViewById<Spinner>(R.id.spExpenseCategory)
        val dateButton = findViewById<Button>(R.id.btnSelectDate)
        val description = findViewById<EditText>(R.id.etExpenseDescription)
        val saveButton = findViewById<Button>(R.id.btnSaveExpense)

        // Category dropdown
        val categories = listOf(
            "Select Category",
            "Food",
            "Transport",
            "Shopping",
            "Bills",
            "Entertainment",
            "Health",
            "Other"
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

        // Date picker
        var selectedDate = ""

        dateButton.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    selectedDate = "$year-${month + 1}-$day"
                    dateButton.text = selectedDate
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Save button
        saveButton.setOnClickListener {

            val expenseTitle = title.text.toString().trim()
            val expenseAmount = amount.text.toString().trim()

            when {
                expenseTitle.isEmpty() -> {
                    title.error = "Please enter expense title"
                }

                expenseAmount.isEmpty() -> {
                    amount.error = "Please enter amount"
                }

                expenseAmount.toBigDecimalOrNull() == null ||
                        expenseAmount.toBigDecimal() <= java.math.BigDecimal.ZERO -> {
                    amount.error = "Enter a valid amount greater than zero"
                }

                category.selectedItemPosition == 0 -> {
                    Toast.makeText(
                        this,
                        "Please select a category",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                selectedDate.isEmpty() -> {
                    Toast.makeText(
                        this,
                        "Please select a date",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                else -> {
                    Toast.makeText(
                        this,
                        "Expense validated successfully!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
