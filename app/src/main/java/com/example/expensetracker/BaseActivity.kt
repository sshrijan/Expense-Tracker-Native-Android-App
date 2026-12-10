package com.example.expensetracker

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageButton
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

open class BaseActivity : AppCompatActivity() {

    override fun setContentView(layoutResID: Int) {

        // Inflate the Activity's original layout
        val contentView = LayoutInflater.from(this)
            .inflate(layoutResID, null, false)

        // Create the reusable DrawerLayout
        val drawerLayout = DrawerLayout(this)

        drawerLayout.addView(
            contentView,
            DrawerLayout.LayoutParams(
                DrawerLayout.LayoutParams.MATCH_PARENT,
                DrawerLayout.LayoutParams.MATCH_PARENT
            )
        )

        // Create the NavigationView
        val navigationView = NavigationView(this).apply {
            inflateMenu(R.menu.drawer_menu)
            setBackgroundColor(Color.WHITE)
            itemTextColor = android.content.res.ColorStateList.valueOf(
                Color.rgb(32, 33, 43)
            )
            itemIconTintList = android.content.res.ColorStateList.valueOf(
                Color.rgb(32, 33, 43)
            )
        }

        val drawerParams = DrawerLayout.LayoutParams(
            (280 * resources.displayMetrics.density).toInt(),
            DrawerLayout.LayoutParams.MATCH_PARENT
        ).apply {
            gravity = GravityCompat.START
        }

        drawerLayout.addView(navigationView, drawerParams)

        // Display the Activity with its drawer
        super.setContentView(drawerLayout)

        // Connect the hamburger button
        val menuButton = findViewById<ImageButton>(R.id.btnMenu)

        menuButton?.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // Handle drawer menu selections
        navigationView.setNavigationItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_dashboard ->
                    startActivity(Intent(this, MainActivity::class.java))

                R.id.nav_profile ->
                    startActivity(Intent(this, ProfileActivity::class.java))

                R.id.nav_add_expense ->
                    startActivity(Intent(this, AddExpenseActivity::class.java))

                R.id.nav_expenses ->
                    startActivity(Intent(this, ExpenseListActivity::class.java))

                R.id.nav_analytics ->
                    startActivity(Intent(this, AnalyticsActivity::class.java))

                R.id.nav_budget ->
                    startActivity(Intent(this, BudgetActivity::class.java))

                R.id.nav_settings ->
                    startActivity(Intent(this, SettingsActivity::class.java))

                R.id.nav_logout -> {
                    val preferences = getSharedPreferences(
                        "ExpenseTrackerAuth",
                        MODE_PRIVATE
                    )

                    preferences.edit().clear().apply()

                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)
                    finish()
                }
            }

            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }
}
