package com.example.cams

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistrationActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val etRoll = findViewById<EditText>(R.id.etRoll)
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etContact = findViewById<EditText>(R.id.etContact)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvSignIn = findViewById<TextView>(R.id.tvSignIn)

        // Sign In click
        tvSignIn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnRegister.setOnClickListener {
            val roll = etRoll.text.toString().trim()
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val contact = etContact.text.toString().trim()

            // Validation
            if (roll.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Roll, Email, and Password are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if email already exists
            auth.fetchSignInMethodsForEmail(email)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val signInMethods = task.result?.signInMethods
                        if (signInMethods?.isNotEmpty() == true) {
                            Toast.makeText(this, "Email already registered", Toast.LENGTH_SHORT).show()
                        } else {
                            // Email not used, proceed with registration
                            auth.createUserWithEmailAndPassword(email, password)
                                .addOnCompleteListener { regTask ->
                                    if (regTask.isSuccessful) {

                                        // Determine collection based on roll number
                                        val collectionName = if (roll.lowercase().startsWith("tr")) "teachers" else "students"

                                        val userMap = hashMapOf(
                                            "roll" to roll,
                                            "name" to name,
                                            "email" to email,
                                            "contact" to contact
                                        )

                                        db.collection(collectionName).document(auth.currentUser!!.uid).set(userMap)
                                        Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show()
                                        startActivity(Intent(this, LoginActivity::class.java))
                                        finish()
                                    } else {
                                        Toast.makeText(this, "Error: ${regTask.exception?.message}", Toast.LENGTH_LONG).show()
                                    }
                                }
                        }
                    } else {
                        Toast.makeText(this, "Error checking email: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }
}
