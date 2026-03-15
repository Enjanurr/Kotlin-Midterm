package com.example.practice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val userName = findViewById<EditText>(R.id.loginUsername);
        val password = findViewById<EditText>(R.id.loginPassword);
        val loginButton = findViewById<Button>(R.id.btnLogin);
        val toRegister = findViewById<TextView>(R.id.navToRegister)

        toRegister.setOnClickListener{
            val intent = Intent(this,Register::class.java)
            startActivity(intent)
        }


        loginButton.setOnClickListener{
            val prefs = getSharedPreferences("Auth", MODE_PRIVATE)
            val storedUsername = prefs.getString("USERNAME","")
            val storedPassword = prefs.getString("PASSWORD","")

            if(userName.text.toString().trim() == storedUsername && password.text.toString().trim() == storedPassword){
                Toast.makeText(this,"Login Successfull",Toast.LENGTH_SHORT).show()

                val intent = Intent(this,GrowthInput::class.java)
                startActivity(intent)
            }else{
                Toast.makeText(this,"Login Failed",Toast.LENGTH_SHORT).show();
            }
        }
    }
}