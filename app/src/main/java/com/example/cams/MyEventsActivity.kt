package com.example.cams

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MyEventsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_events)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavMyEvents)

        val tabUpcoming = findViewById<TextView>(R.id.tabUpcoming)
        val tabPast = findViewById<TextView>(R.id.tabPast)
        val emptyTitle = findViewById<TextView>(R.id.emptyTitle)
        val emptyDescription = findViewById<TextView>(R.id.emptyDescription)

        bottomNav.selectedItemId = R.id.nav_events

        tabUpcoming.setOnClickListener {
            tabUpcoming.setBackgroundColor(Color.parseColor("#1B365D"))
            tabUpcoming.setTextColor(Color.WHITE)

            tabPast.setBackgroundColor(Color.TRANSPARENT)
            tabPast.setTextColor(Color.parseColor("#666666"))

            emptyTitle.text = "No Upcoming Events"
            emptyDescription.text =
                "You haven't registered for any upcoming events yet. Browse notices to find events!"
        }

        tabPast.setOnClickListener {
            tabPast.setBackgroundColor(Color.parseColor("#1B365D"))
            tabPast.setTextColor(Color.WHITE)

            tabUpcoming.setBackgroundColor(Color.TRANSPARENT)
            tabUpcoming.setTextColor(Color.parseColor("#666666"))

            emptyTitle.text = "No Past Events"
            emptyDescription.text =
                "You have not attended any past events yet."
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> true

                R.id.nav_profile -> {
                    startActivity(Intent(this, StudentProfileActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_events -> {
                    startActivity(Intent(this, MyEventsActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_notifications -> {
                    startActivity(Intent(this, NotificationsActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }

    }
}
