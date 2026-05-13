package com.example.raithavarta

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            // Demo Credentials
            if (user == "admin" && pass == "1234") {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()

                // This line opens your main screen with the Paddy cards
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                finish() // This removes Login from the "Back Stack"
            } else {
                Toast.makeText(this, "Wrong Credentials / ತಪ್ಪು ವಿವರಗಳು", Toast.LENGTH_SHORT).show()
            }
        }
    }
}