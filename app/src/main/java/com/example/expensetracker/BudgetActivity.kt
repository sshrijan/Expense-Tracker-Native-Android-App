package com.example.expensetracker

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import java.text.NumberFormat
import java.util.Locale

class BudgetActivity : BaseActivity() {

    private val monthlySpent = 18450L
    private var monthlyBudget = 25000L

    private val numberFormat = NumberFormat.getNumberInstance(Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_budget)

        updateOverallBudget()

        // Sample category budgets
        updateCategoryBudget(
            R.id.pbFood,
            R.id.tvFoodBudget,
            7500,
            10000
        )

        updateCategoryBudget(
            R.id.pbTransport,
            R.id.tvTransportBudget,
            3000,
            4000
        )

        updateCategoryBudget(
            R.id.pbShopping,
            R.id.tvShoppingBudget,
            5000,
            4000
        )

        updateCategoryBudget(
            R.id.pbEntertainment,
            R.id.tvEntertainmentBudget,
            1000,
            2000
        )

        // Set or update monthly budget
        findViewById<Button>(R.id.btnSetBudget).setOnClickListener {
            showBudgetDialog()
        }
    }

    private fun updateOverallBudget() {

        val totalText = findViewById<TextView>(R.id.tvTotalBudget)
        val spentText = findViewById<TextView>(R.id.tvBudgetSpent)
        val remainingText = findViewById<TextView>(R.id.tvBudgetRemaining)
        val percentageText = findViewById<TextView>(R.id.tvBudgetPercentage)
        val progressBar = findViewById<ProgressBar>(R.id.pbOverallBudget)

        val percentage = if (monthlyBudget > 0) {
            monthlySpent * 100.0 / monthlyBudget
        } else {
            0.0
        }

        val remaining = monthlyBudget - monthlySpent

        totalText.text = "NPR ${numberFormat.format(monthlyBudget)}"
        spentText.text = "Spent: NPR ${numberFormat.format(monthlySpent)}"

        remainingText.text = if (remaining >= 0) {
            "NPR ${numberFormat.format(remaining)} remaining"
        } else {
            "NPR ${numberFormat.format(-remaining)} over budget"
        }

        percentageText.text = String.format(
            Locale.US,
            "%.1f%%",
            percentage
        )

        progressBar.progress = percentage.toInt().coerceIn(0, 100)
    }

    private fun updateCategoryBudget(
        progressId: Int,
        textId: Int,
        spent: Long,
        budget: Long
    ) {

        val progressBar = findViewById<ProgressBar>(progressId)
        val budgetText = findViewById<TextView>(textId)

        val percentage = if (budget > 0) {
            spent * 100.0 / budget
        } else {
            0.0
        }

        progressBar.progress = percentage.toInt().coerceIn(0, 100)

        budgetText.text =
            "Spent NPR ${numberFormat.format(spent)} / " +
                    "Budget NPR ${numberFormat.format(budget)}"

        if (spent > budget) {
            budgetText.text = budgetText.text.toString() + " • EXCEEDED"
            budgetText.setTextColor(
                android.graphics.Color.RED
            )
        }
    }

    private fun showBudgetDialog() {

        val input = EditText(this)

        input.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        input.hint = "Enter monthly budget (NPR)"

        AlertDialog.Builder(this)
            .setTitle("Set Monthly Budget")
            .setMessage("Enter your new monthly spending limit.")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->

                val newBudget = input.text.toString().toLongOrNull()

                if (newBudget == null || newBudget <= 0) {

                    Toast.makeText(
                        this,
                        "Please enter a valid budget",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    monthlyBudget = newBudget
                    updateOverallBudget()

                    Toast.makeText(
                        this,
                        "Monthly budget updated!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
