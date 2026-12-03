package com.example.expensetracker

import android.app.Activity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExpenseListActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense_list)

        val recyclerView = findViewById<RecyclerView>(R.id.rvExpenses)

                val expenses = listOf(
                Expense("Groceries", "Food", "1200"),
                Expense("Bus Fare", "Transport", "50"),
                Expense("Coffee", "Food", "180"),
                Expense("New Shoes", "Shopping", "2500"),
                Expense("Internet Bill", "Bills", "1000"),
                Expense("Movie Ticket", "Entertainment", "500")
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ExpenseAdapter(expenses)
    }
}