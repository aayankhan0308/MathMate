package com.example.mathmate

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OddEvenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_odd_even)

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
            if (number % 2 == 0) {
                tvResult.text = "$number is an Even Number ✅"
                tvResult.setTextColor(getColor(R.color.sky_blue))
            } else {
                tvResult.text = "$number is an Odd Number 🔶"
                tvResult.setTextColor(0xFFFFB347.toInt())
            }
        }
    }
}