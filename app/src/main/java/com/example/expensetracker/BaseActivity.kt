
package com.example.expensetracker

import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.ImageButton
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

open class BaseActivity : AppCompatActivity() {

    override fun setContentView(layoutResID: Int) {

        // Inflate the original activity layout
        val contentView = LayoutInflater.from(this)
            .inflate(layoutResID, null, false)

        // Create the DrawerLayout
        val drawerLayout = DrawerLayout(this).apply {
            setBackgroundColor(Color.TRANSPARENT)
        }

        drawerLayout.addView(
            contentView,
            DrawerLayout.LayoutParams(
                DrawerLayout.LayoutParams.MATCH_PARENT,
                DrawerLayout.LayoutParams.MATCH_PARENT
            )
        )

        // Create NavigationView
        // Create NavigationView
        val navigationView = NavigationView(this).apply {
            inflateMenu(R.menu.drawer_menu)

            setBackgroundColor(
                ContextCompat.getColor(context, R.color.card_background)
            )

            itemTextColor = ContextCompat.getColorStateList(
                context, R.color.primary_text
            )

            itemIconTintList = ContextCompat.getColorStateList(
                context, R.color.primary_text
            )
        }

        val drawerParams = DrawerLayout.LayoutParams(
            (280 * resources.displayMetrics.density).toInt(),
            DrawerLayout.LayoutParams.MATCH_PARENT
        ).apply {
            gravity = GravityCompat.START
        }

        drawerLayout.addView(navigationView, drawerParams)

        // Outer container provides the system bar background
        val rootLayout = FrameLayout(this).apply {
            setBackgroundColor(Color.rgb(18, 18, 18))
        }

        rootLayout.addView(
            drawerLayout,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        super.setContentView(rootLayout)

        // Enable edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)

        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT
        window.isNavigationBarContrastEnforced = false

        // Use white system icons
        WindowCompat.getInsetsController(window, rootLayout).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        // Keep DrawerLayout below the system bars
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { _, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val params = drawerLayout.layoutParams as FrameLayout.LayoutParams

            params.setMargins(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            drawerLayout.layoutParams = params

            insets
        }

        ViewCompat.requestApplyInsets(rootLayout)

        // Hamburger button
        val menuButton = findViewById<ImageButton>(R.id.btnMenu)

        menuButton?.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // Handle drawer selections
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
