package com.example.cams

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.firestore.FirebaseFirestore


class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoticeAdapter
    private val noticeList = mutableListOf<Notice>()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_dashboard)

        recyclerView = findViewById(R.id.recyclerStudent)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NoticeAdapter(noticeList)
        recyclerView.adapter = adapter

        // Load notices from Firestore
        fetchNoticesFromFirestore()

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavStudent)
        bottomNav.selectedItemId = R.id.nav_home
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

    private fun fetchNoticesFromFirestore() {
        db.collection("notices")
            .get()
            .addOnSuccessListener { result ->
                noticeList.clear()
                for (doc in result) {
                    val notice = doc.toObject(Notice::class.java)
                    noticeList.add(notice)
                }
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to load notices: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
