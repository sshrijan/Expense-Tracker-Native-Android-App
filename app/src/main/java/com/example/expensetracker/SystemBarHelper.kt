
package com.example.expensetracker

import android.app.Activity
import android.graphics.Color
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

object SystemBarHelper {

    fun configure(activity: Activity) {
        val window = activity.window
        val content = activity.findViewById<FrameLayout>(android.R.id.content)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT
        window.isNavigationBarContrastEnforced = false

        WindowCompat.getInsetsController(window, content).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        content.setBackgroundColor(Color.rgb(18, 18, 18))

        val screen = content.getChildAt(0) ?: return

        ViewCompat.setOnApplyWindowInsetsListener(content) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val params = screen.layoutParams as FrameLayout.LayoutParams
            params.setMargins(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )
            screen.layoutParams = params

            insets
        }

        ViewCompat.requestApplyInsets(content)
    }
}
