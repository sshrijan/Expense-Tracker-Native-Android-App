package com.example.expensetracker

import android.os.Bundle
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.adapter.ExpenseAdapter
import com.example.expensetracker.data.local.DatabaseProvider
import com.example.expensetracker.repository.ExpenseRepository
import com.example.expensetracker.viewmodel.ExpenseViewModel
import com.example.expensetracker.viewmodel.ExpenseViewModelFactory
import kotlinx.coroutines.launch

class ExpenseListActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense_list)

        // 1. Get Room database instance
        val database = DatabaseProvider.getDatabase(this)

        // 2. Get DAO
        val expenseDao = database.expenseDao()

        // 3. Create repository with DAO
        val repository = ExpenseRepository(expenseDao)

        // 4. Create Factory
        val factory = ExpenseViewModelFactory(repository)

        // 5. Create ViewModel
        val viewModel = ViewModelProvider(this, factory)
            .get(ExpenseViewModel::class.java)

        // RecyclerView setup
        val recyclerView = findViewById<RecyclerView>(R.id.rvExpenses)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = ExpenseAdapter(emptyList())
        recyclerView.adapter = adapter

        // Observe database expenses
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.expenses.collect { expenseList ->
                    adapter.updateExpenses(expenseList)
                }
            }
        }
    }
}
