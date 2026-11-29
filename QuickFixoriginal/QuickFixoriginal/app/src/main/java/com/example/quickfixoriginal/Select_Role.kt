package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Select_Role : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_role)

        // Find the back button
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Set click listener to navigate back to Onboardscreen3
        btnBack.setOnClickListener {
            val intent = Intent(this, Select_Location::class.java)
            startActivity(intent)
            finish() // Close current activity to prevent stacking
        }

        // Find the Continue button
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        // Set click listener to navigate to Select_Location
        btnContinue.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
       }
    }
}
