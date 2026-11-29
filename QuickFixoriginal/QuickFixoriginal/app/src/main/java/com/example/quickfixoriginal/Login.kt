package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Find the back button
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Set click listener to navigate back to Onboardscreen3
        btnBack.setOnClickListener {
            val intent = Intent(this, Select_Role::class.java)
            startActivity(intent)
            finish() // Close current activity to prevent stacking
        }

         //Find the Login button
        val btnContinue = findViewById<Button>(R.id.btnLogin)
        val tvRegister =  findViewById<TextView>(R.id.tvRegister)
        val tvForgrtpwd = findViewById<TextView>(R.id.tvForgetpwd)

        // Set click listener to navigate to Select_Location
        btnContinue.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        tvRegister.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }

        tvForgrtpwd.setOnClickListener {
            val intent = Intent(this, OTP::class.java)
            startActivity(intent)
        }
    }
}
