package com.example.mathmate

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<android.widget.LinearLayout>(R.id.cardPrime).setOnClickListener {
            startActivity(Intent(this, PrimeActivity::class.java))
        }

        findViewById<android.widget.LinearLayout>(R.id.cardOddEven).setOnClickListener {
            startActivity(Intent(this, OddEvenActivity::class.java))
        }

        findViewById<android.widget.LinearLayout>(R.id.cardFactorial).setOnClickListener {
            startActivity(Intent(this, FactorialActivity::class.java))
        }
    }
}