package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class OTP : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)

        // Find the back button
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Set click listener to navigate back to Onboardscreen3
        btnBack.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
            finish() // Close current activity to prevent stacking
        }

        //Find the Register button
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        // Set click listener to navigate to Select_Location
        btnContinue.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }
    }
}
