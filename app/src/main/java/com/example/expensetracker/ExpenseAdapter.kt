package com.example.expensetracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ExpenseAdapter(
    private val expenseList: List<Expense>
) : RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder>() {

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
        val expense = expenseList[position]

        holder.name.text = expense.name
        holder.category.text = expense.category
        holder.amount.text = expense.amount

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ExpenseDetailsActivity::class.java)

            intent.putExtra("title", expense.name)
            intent.putExtra("amount", expense.amount)
            intent.putExtra("category", expense.category)
            intent.putExtra("date", "03 Dec 2026")
            intent.putExtra("description", "Sample expense description")

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return expenseList.size
    }
}