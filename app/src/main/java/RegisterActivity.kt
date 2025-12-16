package com.example.atry

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_register)

        // Get references to buttons and text
        val loginText = findViewById<TextView>(R.id.tvLogin)
        val logInWithButton = findViewById<MaterialButton>(R.id.btnLogInWith)
        val signUpButton = findViewById<MaterialButton>(R.id.btnSignUp)

        // Login text click - go back to login page
        loginText.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Close register activity
        }

        // Log in with button click - go back to login page
        logInWithButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Close register activity
        }

        // Sign Up button click - go back to login page (for now)
        signUpButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Close register activity
        }
    }
}