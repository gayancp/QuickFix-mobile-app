package com.example.quickfixoriginal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

//        // Find the back button
//        val btnBack = findViewById<ImageView>(R.id.btnBack)
//
//        // Set click listener to navigate back to Onboardscreen3
//        btnBack.setOnClickListener {
//            val intent = Intent(this, OTP::class.java)
//            startActivity(intent)
//            finish() // Close current activity to prevent stacking
//        }

        //Find the Register button
//        val btnBooking = findViewById<ImageView>(R.id.btnBooking)
//
//        // Set click listener to navigate to Select_Location
//        btnBooking.setOnClickListener {
//            val intent = Intent(this, Booking::class.java)
//            startActivity(intent)
//        }

        val btnProfile = findViewById<ImageView>(R.id.btnProfile)

        // Set click listener to navigate to Select_Location
        btnProfile.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }

       val btnChat = findViewById<ImageView>(R.id.btnChat)

        // Set click listener to navigate to Select_Location
        btnChat.setOnClickListener {
            val intent = Intent(this, Chat1::class.java)
            startActivity(intent)
        }

        val btnNotification = findViewById<ImageView>(R.id.btnNotification)

        // Set click listener to navigate to Select_Location
        btnNotification.setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            startActivity(intent)
        }

        val iconPlumbing = findViewById<LinearLayout>(R.id.plumbing)

        // Set click listener to navigate to Select_Location
        iconPlumbing.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconElectrical = findViewById<LinearLayout>(R.id.electrical)

        // Set click listener to navigate to Select_Location
        iconElectrical.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconMason = findViewById<LinearLayout>(R.id.mason)

        // Set click listener to navigate to Select_Location
        iconMason.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconBeauty = findViewById<LinearLayout>(R.id.beauty)

        // Set click listener to navigate to Select_Location
        iconBeauty.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconElectrical2 = findViewById<LinearLayout>(R.id.electrical2)

        // Set click listener to navigate to Select_Location
        iconElectrical2.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconPaint  = findViewById<LinearLayout>(R.id.paint)

        // Set click listener to navigate to Select_Location
    iconPaint.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconPlumbing2  = findViewById<LinearLayout>(R.id.plumbin2)

        // Set click listener to navigate to Select_Location
        iconPlumbing2.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconCarpenter = findViewById<LinearLayout>(R.id.carpenter)

        // Set click listener to navigate to Select_Location
        iconCarpenter.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconCleaning = findViewById<LinearLayout>(R.id.cleaning)

        // Set click listener to navigate to Select_Location
        iconCleaning.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconGardening = findViewById<LinearLayout>(R.id.gardening)

        // Set click listener to navigate to Select_Location
        iconGardening.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconMoterMechanic = findViewById<LinearLayout>(R.id.motermechanic)

        // Set click listener to navigate to Select_Location
        iconMoterMechanic.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconCaring = findViewById<LinearLayout>(R.id.caring)

        // Set click listener to navigate to Select_Location
        iconCaring.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconRoofing = findViewById<LinearLayout>(R.id.roofing)

        // Set click listener to navigate to Select_Location
        iconRoofing.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        val iconDecorate = findViewById<LinearLayout>(R.id.decorating)

        // Set click listener to navigate to Select_Location
        iconDecorate.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }
    }
}
