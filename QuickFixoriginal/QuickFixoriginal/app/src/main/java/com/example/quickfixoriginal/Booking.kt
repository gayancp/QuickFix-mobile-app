package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Booking : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        // Find the back button
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Set click listener to navigate back to Onboardscreen3
        btnBack.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish() // Close current activity to prevent stacking
        }

        //Find the Register button
        val btnBooking = findViewById<ImageView>(R.id.btnHome)

        // Set click listener to navigate to Select_Location
        btnBooking.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }

        val btnConfirm = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnConfirm)

        // Set click listener to navigate to Select_Location
        btnConfirm.setOnClickListener {
            val intent = Intent(this, BookingConfirmation::class.java)
            startActivity(intent)
            finish()
        }

        //Find the Register button
        val btnChat = findViewById<ImageView>(R.id.btnChat)

        // Set click listener to navigate to Select_Location
        btnChat.setOnClickListener {
            val intent = Intent(this, Chat1::class.java)
            startActivity(intent)
        }

        val btnNotification = findViewById<ImageView>(R.id.btnBooking)

        // Set click listener to navigate to Select_Location
        btnNotification.setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            startActivity(intent)
        }
    }
}
