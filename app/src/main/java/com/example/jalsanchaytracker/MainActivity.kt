package com.example.jalsanchaytracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Connect with activity_main.xml
        setContentView(R.layout.activity_main)

        // Button from activity_main.xml
        val btnStart = findViewById<Button>(R.id.btnStart)

        // Open Setup Screen
        btnStart.setOnClickListener {

            val intent = Intent(this, SetupActivity::class.java)
            startActivity(intent)

        }
    }
}