package com.example.cams

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class TeacherProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var tvName: TextView
    private lateinit var tvRoll: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvContact: TextView
    private lateinit var tvDepartment: TextView
    private lateinit var profileImage: ImageView
    private lateinit var btnSignOut: Button
    private lateinit var btnUpdate: Button
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_profile)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // 🔹 Link UI
        tvName = findViewById(R.id.tvName)
        tvRoll = findViewById(R.id.tvRoll)
        tvEmail = findViewById(R.id.tvEmail)
        tvContact = findViewById(R.id.tvContact)
        tvDepartment = findViewById(R.id.tvDepartment)
        profileImage = findViewById(R.id.profileImage)
        btnSignOut = findViewById(R.id.btnSignOut)
        btnUpdate = findViewById(R.id.btnUpdateProfile)
        bottomNav = findViewById(R.id.bottomNavTeacher)

        loadTeacherProfile()

        // 🔹 Sign Out Button
        btnSignOut.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // 🔹 Update Button (optional: opens a new activity for editing)
        btnUpdate.setOnClickListener {
            val intent = Intent(this, UpdateTeacherProfileActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Bottom Navigation
        bottomNav.selectedItemId = R.id.nav_profile
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, TeacherDashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_events -> {
                    startActivity(Intent(this, MyPostsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_notifications -> {
                    startActivity(Intent(this, NotificationsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }

    private fun loadTeacherProfile() {
        val userId = auth.currentUser?.uid ?: return
        val docRef = db.collection("teachers").document(userId)

        docRef.get().addOnSuccessListener { document ->
            if (document != null && document.exists()) {
                tvName.text = document.getString("name") ?: "Name"
                tvRoll.text = document.getString("roll") ?: "TR000"
                tvEmail.text = document.getString("email") ?: "email@example.com"
                tvContact.text = document.getString("contact") ?: "0000000000"
                tvDepartment.text = "Department: ${document.getString("department") ?: "N/A"}"

                // Optionally: load profile image URL with Glide or Picasso
                // val imageUrl = document.getString("profileImage")
                // Glide.with(this).load(imageUrl).into(profileImage)
            }
        }.addOnFailureListener { e ->
            tvName.text = "Error loading profile"
            e.printStackTrace()
        }
    }
}
