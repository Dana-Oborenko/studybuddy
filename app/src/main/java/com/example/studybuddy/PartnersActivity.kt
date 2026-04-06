package com.example.studybuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PartnersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_partners)

        val btnBackHome = findViewById<Button>(R.id.btnBackHomePartners)

        val btnAnna = findViewById<Button>(R.id.btnConnectAnna)
        val btnSam = findViewById<Button>(R.id.btnConnectSam)
        val btnLilly = findViewById<Button>(R.id.btnConnectLilly)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        btnAnna.setOnClickListener {
            Toast.makeText(this, "Request sent. Please wait for approval.", Toast.LENGTH_SHORT).show()
        }

        btnSam.setOnClickListener {
            Toast.makeText(this, "Request sent. Please wait for approval.", Toast.LENGTH_SHORT).show()
        }

        btnLilly.setOnClickListener {
            Toast.makeText(this, "Request sent. Please wait for approval.", Toast.LENGTH_SHORT).show()
        }
    }
}