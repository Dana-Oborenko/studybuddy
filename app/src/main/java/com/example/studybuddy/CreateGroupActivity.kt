package com.example.studybuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CreateGroupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_group)

        val btnBackToGroups = findViewById<Button>(R.id.btnBackToGroups)
        val btnCreateGroupForm = findViewById<Button>(R.id.btnCreateGroupForm)

        val etGroupName = findViewById<EditText>(R.id.etGroupName)
        val etGroupTopic = findViewById<EditText>(R.id.etGroupTopic)
        val etWhatIsStudied = findViewById<EditText>(R.id.etWhatIsStudied)
        val etRequiredKnowledge = findViewById<EditText>(R.id.etRequiredKnowledge)

        btnBackToGroups.setOnClickListener {
            val intent = Intent(this, GroupsActivity::class.java)
            startActivity(intent)
        }

        btnCreateGroupForm.setOnClickListener {
            val groupName = etGroupName.text.toString().trim()
            val topic = etGroupTopic.text.toString().trim()
            val studied = etWhatIsStudied.text.toString().trim()
            val knowledge = etRequiredKnowledge.text.toString().trim()

            if (groupName.isEmpty() || topic.isEmpty() || studied.isEmpty() || knowledge.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Group created successfully!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, GroupsActivity::class.java)
                startActivity(intent)
            }
        }
    }
}