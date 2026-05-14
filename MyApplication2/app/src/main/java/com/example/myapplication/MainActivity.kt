package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val searchDestination = findViewById<EditText>(R.id.searchDestination)
        val planButton = findViewById<Button>(R.id.planButton)

        planButton.setOnClickListener {
            val destination = searchDestination.text.toString().trim()

            if (destination.isEmpty()) {
                Toast.makeText(
                    this,
                    "Te rog introdu o destinație",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Excursie către $destination planificată!",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}