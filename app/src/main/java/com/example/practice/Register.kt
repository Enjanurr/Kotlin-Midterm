package com.example.practice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        val registerUsername = findViewById<EditText>(R.id.registerUsername)
        val registerPassword = findViewById<EditText>(R.id.registerPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val toLogin = findViewById<TextView>(R.id.navToLogin)

        toLogin.setOnClickListener {
            val intent = Intent(this,Login::class.java)
            startActivity(intent)
        }


        btnRegister.setOnClickListener{
            val prefs = getSharedPreferences("Auth", MODE_PRIVATE)

            prefs.edit()
                .putString("USERNAME",registerUsername.text.toString())
                .putString("PASSWORD", registerPassword.text.toString())
                .apply()

            val intent = Intent(this,Login::class.java)
            startActivity(intent)
        }
    }
}