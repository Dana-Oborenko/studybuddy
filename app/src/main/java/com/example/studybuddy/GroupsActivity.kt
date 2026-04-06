package com.example.studybuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GroupsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_groups)

        val btnBackHome = findViewById<Button>(R.id.btnBackHomeGroups)
        val btnMathGroup = findViewById<Button>(R.id.btnMathGroup)
        val btnTechGroup = findViewById<Button>(R.id.btnTechGroup)
        val btnPhysicsGroup = findViewById<Button>(R.id.btnPhysicsGroup)
        val btnCreateGroup = findViewById<Button>(R.id.btnCreateGroup)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        btnMathGroup.setOnClickListener {
            Toast.makeText(this, "Welcome to the Math group!", Toast.LENGTH_SHORT).show()
        }

        btnTechGroup.setOnClickListener {
            Toast.makeText(this, "Welcome to the Technology project group!", Toast.LENGTH_SHORT).show()
        }

        btnPhysicsGroup.setOnClickListener {
            Toast.makeText(this, "Welcome to the Physics Study group!", Toast.LENGTH_SHORT).show()
        }

        btnCreateGroup.setOnClickListener {
            val intent = Intent(this, CreateGroupActivity::class.java)
            startActivity(intent)
        }
    }
}