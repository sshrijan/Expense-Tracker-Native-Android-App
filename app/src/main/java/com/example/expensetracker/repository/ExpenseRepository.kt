
package com.example.expensetracker.repository

import com.example.expensetracker.data.local.dao.ExpenseDao
import com.example.expensetracker.data.local.entity.ExpenseEntity
import com.example.expensetracker.model.Expense
import kotlinx.coroutines.flow.map

class ExpenseRepository(
    private val expenseDao: ExpenseDao
) {

    val expenses = expenseDao.getAllExpenses().map { entities ->
        entities.map { entity ->
            Expense(
                name = entity.name,
                category = entity.category,
                amount = entity.amount,
                currencyCode = entity.currencyCode
            )
        }
    }

    suspend fun addExpense(expense: Expense) {
        val entity = ExpenseEntity(
            name = expense.name,
            category = expense.category,
            amount = expense.amount,
            currencyCode = expense.currencyCode
        )

        expenseDao.insertExpense(entity)
    }
}
