package com.example.expensetracker.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.model.Expense
import com.example.expensetracker.ExpenseDetailsActivity
import com.example.expensetracker.R

class ExpenseAdapter(
    private var expenses: List<Expense>
) : RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder>() {

    fun updateExpenses(newExpenses: List<Expense>) {
        expenses = newExpenses
        notifyDataSetChanged()
    }

    class ExpenseViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.tvExpenseName)
        val category: TextView = itemView.findViewById(R.id.tvExpenseCategory)
        val amount: TextView = itemView.findViewById(R.id.tvExpenseAmount)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExpenseViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)

        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ExpenseViewHolder,
        position: Int
    ) {
        val expense = expenses[position]

        holder.name.text = expense.name
        holder.category.text = expense.category

        holder.amount.text = "${expense.currencyCode} ${expense.amount}"

        holder.itemView.setOnClickListener {
            val intent = Intent(
                holder.itemView.context,
                ExpenseDetailsActivity::class.java
            )

            intent.putExtra("title", expense.name)
            intent.putExtra("amount", expense.amount)
            intent.putExtra("currencyCode", expense.currencyCode)
            intent.putExtra("category", expense.category)
            intent.putExtra("date", "03 Dec 2026")
            intent.putExtra("description", "Sample expense description")

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return expenses.size
    }
}