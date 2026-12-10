package com.example.expensetracker.model

data class Expense (
    val name: String,
    val category: String,
    val amount: Int,
    val currencyCode: String = "NPR"

)