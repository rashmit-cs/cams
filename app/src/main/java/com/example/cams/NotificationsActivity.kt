package com.example.cams

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class NotificationsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavNotifications)

        bottomNav.selectedItemId = R.id.nav_notifications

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
