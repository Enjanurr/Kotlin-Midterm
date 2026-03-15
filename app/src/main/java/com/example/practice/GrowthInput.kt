package com.example.practice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GrowthInput : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_growth_input)

        val inputName = findViewById<EditText>(R.id.inputName)
        val inputBirthdate = findViewById<EditText>(R.id.inputBirdthdate)
        val inputWeight = findViewById<EditText>(R.id.inputWeight)
        val inputHeight = findViewById<EditText>(R.id.inputHeight)
        val inputMilestone = findViewById<EditText>(R.id.inputMilestones)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)


        btnSubmit.setOnClickListener{
            val prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE)

            prefs.edit().putString("USERNAME",inputName.text.toString())
                .putString("BIRTHDAY",inputBirthdate.text.toString())
                .putString("WEIGHT",inputWeight.text.toString())
                .putString("HEIGHT",inputHeight.text.toString())
                .putString("MILESTONE",inputMilestone.text.toString())
                .apply()

            startActivity(Intent(this,GrowthEdit::class.java))
        }
    }
}