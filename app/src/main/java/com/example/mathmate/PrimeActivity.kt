package com.example.mathmate

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PrimeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_prime)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<TextView>(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnCheck.setOnClickListener {
            val input = etNumber.text.toString()
            if (input.isEmpty()) {
                tvResult.text = "Please enter a number"
                tvResult.setTextColor(getColor(R.color.grey_text))
                return@setOnClickListener
            }
            val number = input.toInt()
            if (isPrime(number)) {
                tvResult.text = "$number is a Prime Number ✅"
                tvResult.setTextColor(getColor(R.color.sky_blue))
            } else {
                tvResult.text = "$number is NOT a Prime Number ❌"
                tvResult.setTextColor(0xFFFF6B6B.toInt())
            }
        }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }
}