package com.example.myapplication5

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate


class MainActivity : AppCompatActivity() {

    private var isNightMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // UI References
        val billAmountInput = findViewById<EditText>(R.id.billAmountInput)
        val tipPercentageInput = findViewById<EditText>(R.id.tipPercentageInput)
        val calculateButton = findViewById<Button>(R.id.calculateButton)
        val themeToggleButton = findViewById<Button>(R.id.themeToggleButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        // Calculate Tip Button
        calculateButton.setOnClickListener {
            val billText = billAmountInput.text.toString()
            val tipText = tipPercentageInput.text.toString()

            if (billText.isEmpty() || tipText.isEmpty()) {
                resultText.text = "⚠ Please enter both bill and tip percentage."
                return@setOnClickListener
            }

            val billAmount = billText.toDouble()
            val tipPercentage = tipText.toDouble()

            val tipAmount = billAmount * (tipPercentage / 100)
            val totalAmount = billAmount + tipAmount

            resultText.text = "Tip: ₦%.2f\nTotal: ₦%.2f".format(tipAmount, totalAmount)
        }

        // Theme Toggle Button
        themeToggleButton.setOnClickListener {
            isNightMode = !isNightMode
            if (isNightMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                themeToggleButton.text = "☀ Switch to Day Mode"
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                themeToggleButton.text = "🌙 Switch to Night Mode"
            }
        }
    }
}
