package com.example.cams

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyPostsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_posts)

        val title = intent.getStringExtra("title")
        val description = intent.getStringExtra("description")

        if (title != null && description != null) {

            // Optional Toast (for testing)
            Toast.makeText(this, "$title - $description", Toast.LENGTH_LONG).show()

            // If you have TextViews in XML:
            val tvTitle = findViewById<TextView>(R.id.tvTitle)
            val tvDescription = findViewById<TextView>(R.id.tvDescription)

            tvTitle.text = title
            tvDescription.text = description
        }
    }
}
