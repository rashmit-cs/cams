package com.example.cams

import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvRegister = findViewById(R.id.tvRegister)

        // Role buttons
        val btnStudent = findViewById<Button>(R.id.btnStudent)
        val btnTeacher = findViewById<Button>(R.id.btnTeacher)

        // Default role
        var selectedRole = "student"

        // Make sure you have this color in res/values/colors.xml:
        // <color name="light_gray">#D3D3D3</color>

        // Student button click
        btnStudent.setOnClickListener {
            selectedRole = "student"
            btnStudent.setBackgroundColor(ContextCompat.getColor(this, R.color.purple_500))
            btnStudent.setTextColor(ContextCompat.getColor(this, android.R.color.white))
            btnTeacher.setBackgroundColor(ContextCompat.getColor(this, R.color.light_gray))
            btnTeacher.setTextColor(ContextCompat.getColor(this, android.R.color.black))
        }

        // Teacher button click
        btnTeacher.setOnClickListener {
            selectedRole = "teacher"
            btnTeacher.setBackgroundColor(ContextCompat.getColor(this, R.color.purple_500))
            btnTeacher.setTextColor(ContextCompat.getColor(this, android.R.color.white))
            btnStudent.setBackgroundColor(ContextCompat.getColor(this, R.color.light_gray))
            btnStudent.setTextColor(ContextCompat.getColor(this, android.R.color.black))
        }

        // Register clickable text
        val text = "Not yet registered? Enrolled"
        val spannable = SpannableString(text)
        val start = text.indexOf("Enrolled")
        val end = start + "Enrolled".length
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.purple_500)),
            start, end, 0
        )
        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(this@LoginActivity, RegistrationActivity::class.java))
            }
        }, start, end, 0)
        tvRegister.text = spannable
        tvRegister.movementMethod = LinkMovementMethod.getInstance()

        // Login logic
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()

                        // Navigate based on selected role
                        if (selectedRole == "student") {
                            startActivity(Intent(this, StudentDashboardActivity::class.java))
                        } else {
                            startActivity(Intent(this, TeacherDashboardActivity::class.java))
                        }
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Login Failed: ${task.exception?.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }
}
