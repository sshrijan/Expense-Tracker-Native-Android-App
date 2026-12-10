package com.example.expensetracker

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class ExpenseDetailsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense_details)

        val title = intent.getStringExtra("title") ?: "Unknown"
        val amount = intent.getIntExtra("amount", 0)
        val currencyCode = intent.getStringExtra("currencyCode") ?: "NPR"
        val category = intent.getStringExtra("category") ?: "Other"
        val date = intent.getStringExtra("date") ?: "Not selected"
        val description = intent.getStringExtra("description") ?: "No description"

        findViewById<TextView>(R.id.tvDetailTitle).text = title
        findViewById<TextView>(R.id.tvDetailAmount).text = "$currencyCode $amount"
        findViewById<TextView>(R.id.tvDetailCategory).text = category
        findViewById<TextView>(R.id.tvDetailDate).text = date
        findViewById<TextView>(R.id.tvDetailDescription).text = description

        findViewById<Button>(R.id.btnEditExpense).setOnClickListener {
            val editIntent = Intent(this, EditExpenseActivity::class.java)

            editIntent.putExtra("title", title)
            editIntent.putExtra("amount", amount)
            editIntent.putExtra("currencyCode", currencyCode)
            editIntent.putExtra("category", category)
            editIntent.putExtra("date", date)
            editIntent.putExtra("description", description)

            startActivity(editIntent)
        }

        findViewById<Button>(R.id.btnDeleteExpense).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Delete Expense")
                .setMessage("Are you sure you want to delete this expense?")
                .setPositiveButton("Delete") { _, _ ->
                    Toast.makeText(
                        this,
                        "Expense deleted (demo only)",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }
}