
package com.example.expensetracker

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.data.local.DatabaseProvider
import com.example.expensetracker.model.Expense
import com.example.expensetracker.repository.ExpenseRepository
import com.example.expensetracker.utils.CurrencyPreferences
import com.example.expensetracker.viewmodel.ExpenseViewModel
import com.example.expensetracker.viewmodel.ExpenseViewModelFactory
import java.util.Calendar

class AddExpenseActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val title = findViewById<EditText>(R.id.etExpenseTitle)
        val amount = findViewById<EditText>(R.id.etExpenseAmount)
        val category = findViewById<Spinner>(R.id.spExpenseCategory)
        val dateButton = findViewById<Button>(R.id.btnSelectDate)
        val saveButton = findViewById<Button>(R.id.btnSaveExpense)

        // Create ViewModel with Room dependencies
        val database = DatabaseProvider.getDatabase(this)
        val repository = ExpenseRepository(database.expenseDao())
        val factory = ExpenseViewModelFactory(repository)

        val viewModel = ViewModelProvider(this, factory)
            .get(ExpenseViewModel::class.java)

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
            val parsedAmount = expenseAmount.toIntOrNull()

            when {
                expenseTitle.isEmpty() -> {
                    title.error = "Please enter expense title"
                }

                parsedAmount == null || parsedAmount <= 0 -> {
                    amount.error = "Enter a valid whole amount greater than zero"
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
                    val selectedCurrency =
                        CurrencyPreferences.getCurrencyCode(this)

                    val expense = Expense(
                        name = expenseTitle,
                        category = category.selectedItem.toString(),
                        amount = parsedAmount,
                        currencyCode = selectedCurrency
                    )

                    saveButton.isEnabled = false

                    viewModel.addExpense(expense) {
                        Toast.makeText(
                            this,
                            "Expense saved successfully!",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    }
                }
            }
        }
    }
}
