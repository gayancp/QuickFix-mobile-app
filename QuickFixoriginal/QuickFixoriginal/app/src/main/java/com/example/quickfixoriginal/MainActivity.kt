package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Delay 5 seconds before navigating to Onboardscreen1
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onboardscreen1::class.java)
            startActivity(intent)
            finish() // Finish MainActivity so user can't go back
        }, 5000) // 5000ms = 5 seconds
    }
}
