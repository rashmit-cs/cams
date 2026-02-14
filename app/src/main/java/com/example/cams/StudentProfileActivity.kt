package com.example.cams

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class StudentProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var tvName: TextView
    private lateinit var tvRoll: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvContact: TextView
    private lateinit var profileImage: ImageView
    private lateinit var btnSignOut: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_profile)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Bind views
        tvName = findViewById(R.id.tvName) // You'll need to add these IDs to your XML for dynamic values
        tvRoll = findViewById(R.id.tvRoll)
        tvEmail = findViewById(R.id.tvEmail)
        tvContact = findViewById(R.id.tvContact)
        profileImage = findViewById(R.id.profileImage)
        btnSignOut = findViewById(R.id.btnSignOut)

        // Load profile data from Firestore
        val uid = auth.currentUser?.uid
        if (uid != null) {
            db.collection("users").document(uid).get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {
                        tvName.text = document.getString("name") ?: "N/A"
                        tvRoll.text = document.getString("roll") ?: "N/A"
                        tvEmail.text = document.getString("email") ?: "N/A"
                        tvContact.text = document.getString("contact") ?: "N/A"
                        // Optional: Load profile image if stored as URL in Firestore
                        // Use Glide or Picasso for example
                        // Glide.with(this).load(document.getString("profileUrl")).into(profileImage)
                    }
                }
                .addOnFailureListener {
                    tvName.text = "Error loading profile"
                }
        }

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavProfile)
        bottomNav.selectedItemId = R.id.nav_profile
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, StudentDashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> true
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

        // Sign Out
        btnSignOut.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
