package com.example.expensetracker

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class AnalyticsActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_analytics)

        val totalText = findViewById<TextView>(R.id.tvAnalyticsTotal)
        val comparisonText = findViewById<TextView>(R.id.tvMonthlyComparison)

        totalText.text = "NPR 18,450"
        comparisonText.text = "8.5% less than last month"

        setupPieChart()
        setupBarChart()
    }

    private fun setupPieChart() {

        val pieChart = findViewById<PieChart>(R.id.pieChart)

        val entries = listOf(
            PieEntry(7500f, "Food"),
            PieEntry(5000f, "Shopping"),
            PieEntry(3000f, "Transport"),
            PieEntry(2950f, "Other")
        )

        val dataSet = PieDataSet(entries, "Categories")

        dataSet.colors = listOf(
            Color.rgb(37, 99, 235),
            Color.rgb(22, 163, 74),
            Color.rgb(245, 158, 11),
            Color.rgb(168, 85, 247)
        )

        dataSet.valueTextSize = 12f
        dataSet.valueTextColor = Color.WHITE

        pieChart.data = PieData(dataSet)

        pieChart.description.isEnabled = false
        pieChart.centerText = "NPR 18,450"
        pieChart.setCenterTextSize(16f)
        pieChart.isDrawHoleEnabled = true
        pieChart.legend.isEnabled = true

        pieChart.invalidate()
    }

    private fun setupBarChart() {

        val barChart = findViewById<BarChart>(R.id.barChart)

        val entries = listOf(
            BarEntry(0f, 12000f),
            BarEntry(1f, 15000f),
            BarEntry(2f, 17000f),
            BarEntry(3f, 18450f)
        )

        val dataSet = BarDataSet(entries, "Monthly Spending")
        dataSet.color = Color.rgb(37, 99, 235)
        dataSet.valueTextSize = 11f

        barChart.data = BarData(dataSet)

        val months = listOf("Sep", "Oct", "Nov", "Dec")

        barChart.xAxis.valueFormatter = IndexAxisValueFormatter(months)
        barChart.xAxis.granularity = 1f
        barChart.xAxis.position =
            com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
        barChart.xAxis.setDrawGridLines(false)

        barChart.axisRight.isEnabled = false
        barChart.description.isEnabled = false
        barChart.legend.isEnabled = true

        barChart.invalidate()
    }
}
