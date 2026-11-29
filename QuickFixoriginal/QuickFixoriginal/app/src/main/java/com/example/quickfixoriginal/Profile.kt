package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Find the back button
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Set click listener to navigate back to Onboardscreen3
        btnBack.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish() // Close current activity to prevent stacking
        }

        //Find the Register button
//        val btnContinue = findViewById<Button>(R.id.btnContinue)
//
//        // Set click listener to navigate to Select_Location
//        btnContinue.setOnClickListener {
//            val intent = Intent(this, Home::class.java)
//            startActivity(intent)
//        }

        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Set click listener to navigate to Select_Location
        btnLogout.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        val btnHome = findViewById<ImageView>(R.id.btnHome)

        // Set click listener to navigate to Select_Location
        btnHome.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        val btnNotification = findViewById<ImageView>(R.id.btnBooking)

        // Set click listener to navigate to Select_Location
        btnNotification.setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            startActivity(intent)
        }

        val btnChat = findViewById<ImageView>(R.id.btnChat)

        // Set click listener to navigate to Select_Location
        btnChat.setOnClickListener {
            val intent = Intent(this, Chat1::class.java)
            startActivity(intent)
        }


    }
}
