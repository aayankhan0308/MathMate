package com.example.mathmate

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FactorialActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_factorial)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<TextView>(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnCalculate.setOnClickListener {
            val input = etNumber.text.toString()
            if (input.isEmpty()) {
                tvResult.text = "Please enter a number"
                tvResult.setTextColor(getColor(R.color.grey_text))
                return@setOnClickListener
            }
            val number = input.toInt()
            if (number < 0) {
                tvResult.text = "Factorial undefined for negative numbers"
                tvResult.setTextColor(0xFFFF6B6B.toInt())
                return@setOnClickListener
            }
            if (number > 12) {
                tvResult.text = "Please enter a number ≤ 12"
                tvResult.setTextColor(0xFFFF6B6B.toInt())
                return@setOnClickListener
            }
            val result = factorial(number)
            tvResult.text = "$number! = $result ✅"
            tvResult.setTextColor(getColor(R.color.sky_blue))
        }
    }

    private fun factorial(n: Int): Long {
        if (n == 0 || n == 1) return 1
        return n * factorial(n - 1)
    }
}