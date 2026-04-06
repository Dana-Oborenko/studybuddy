package com.example.studybuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnChat = findViewById<Button>(R.id.btnChat)
        val btnGroups = findViewById<Button>(R.id.btnGroups)
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnFindPartners = findViewById<Button>(R.id.btnFindPartners)

        btnChat.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        btnGroups.setOnClickListener {
            val intent = Intent(this, GroupsActivity::class.java)
            startActivity(intent)
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        btnFindPartners.setOnClickListener {
            val intent = Intent(this, PartnersActivity::class.java)
            startActivity(intent)
        }
    }
}