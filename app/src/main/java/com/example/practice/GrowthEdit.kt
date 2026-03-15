package com.example.practice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GrowthEdit : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_growth_edit)

        val name = findViewById<EditText>(R.id.editName)
        val birthdate = findViewById<EditText>(R.id.editBirdthdate)
        val weight = findViewById<EditText>(R.id.editWeight)
        val height = findViewById<EditText>(R.id.editHeight)
        val milestone = findViewById<EditText>(R.id.editMilestones)
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        val prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE)
        name.setText(prefs.getString("USERNAME",""))
        birthdate.setText(prefs.getString("BIRTHDAY",""))
        weight.setText(prefs.getString("WEIGHT",""))
        height.setText(prefs.getString("HEIGHT",""))
        milestone.setText(prefs.getString("MILESTONE",""))

        btnEdit.setOnClickListener{
            prefs.edit().putString("USERNAME",name.text.toString())
                .putString("BIRTHDAY",birthdate.text.toString())
                .putString("WEIGHT",weight.text.toString())
                .putString("HEIGHT",height.text.toString())
                .putString("MILESTONE",milestone.text.toString())
                .apply()

            Toast.makeText(this,"Data updated", Toast.LENGTH_SHORT).show()
        }

    }
}