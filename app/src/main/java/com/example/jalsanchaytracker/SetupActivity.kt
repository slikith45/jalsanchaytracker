package com.example.jalsanchaytracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SetupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_setup)

        val button = findViewById<Button>(R.id.btnSave)

        button.setOnClickListener {

            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)

        }
    }
}