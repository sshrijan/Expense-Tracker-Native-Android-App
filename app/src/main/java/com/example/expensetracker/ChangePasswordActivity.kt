
package com.example.expensetracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class ChangePasswordActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val etCurrentPassword =
            findViewById<EditText>(R.id.etCurrentPassword)

        val etNewPassword =
            findViewById<EditText>(R.id.etNewPassword)

        val etConfirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)

        val btnUpdatePassword =
            findViewById<Button>(R.id.btnUpdatePassword)

        btnUpdatePassword.setOnClickListener {

            val currentPassword =
                etCurrentPassword.text.toString()

            val newPassword =
                etNewPassword.text.toString()

            val confirmPassword =
                etConfirmPassword.text.toString()

            if (currentPassword.isEmpty()) {
                etCurrentPassword.error = "Enter current password"
                return@setOnClickListener
            }

            if (newPassword.length < 6) {
                etNewPassword.error =
                    "Password must be at least 6 characters"
                return@setOnClickListener
            }

            if (newPassword != confirmPassword) {
                etConfirmPassword.error =
                    "Passwords do not match"
                return@setOnClickListener
            }

            if (currentPassword == newPassword) {
                etNewPassword.error =
                    "New password must be different"
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Validation successful! Password API will be connected later.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
