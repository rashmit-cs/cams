package com.example.cams
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TeacherDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_dashboard)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerEvents)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val eventList = listOf(
            Event("Workshop", "AI/ML Workshop", "Hands-on AI training", "Feb 13"),
            Event("Academic", "Mid-Sem Exam", "Exam schedule released", "Feb 4"),
            Event("Cultural", "Festiva 2026", "Annual cultural fest", "Feb 20"),
            Event("Sports", "Cricket Tournament", "Inter-department match", "Feb 27")
        )

        recyclerView.adapter = EventAdapter(eventList)

        val fab = findViewById<FloatingActionButton>(R.id.fabAdd)
        fab.setOnClickListener {
            val intent = Intent(this, CreateNoticeActivity::class.java)
            startActivity(intent)
        }


        // ✅ ADDED BOTTOM NAVIGATION CODE
        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    true
                }

                // ✅ ONLY CHANGE DONE HERE
                R.id.nav_posts -> {
                    val intent = Intent(this, MyPostsActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }
}
