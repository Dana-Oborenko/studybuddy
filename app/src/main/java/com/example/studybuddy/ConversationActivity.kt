package com.example.studybuddy

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConversationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversation)

        val btnBackToChat = findViewById<Button>(R.id.btnBackToChat)
        val btnSendMessage = findViewById<Button>(R.id.btnSendMessage)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val messagesContainer = findViewById<LinearLayout>(R.id.messagesContainer)
        val tvConversationTitle = findViewById<TextView>(R.id.tvConversationTitle)

        val chatName = intent.getStringExtra("chat_name") ?: "John"
        tvConversationTitle.text = "Chat with $chatName"

        btnBackToChat.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        btnSendMessage.setOnClickListener {
            val messageText = etMessage.text.toString().trim()

            if (messageText.isEmpty()) {
                Toast.makeText(this, "Enter a message first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val userMessage = TextView(this)
            userMessage.text = "You: $messageText"
            userMessage.textSize = 16f
            userMessage.setTextColor(Color.parseColor("#222222"))
            userMessage.setBackgroundColor(Color.parseColor("#D1C4E9"))
            userMessage.setPadding(24, 24, 24, 24)

            val userParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            userParams.bottomMargin = 16
            userMessage.layoutParams = userParams

            messagesContainer.addView(userMessage)

            val replyMessage = TextView(this)
            replyMessage.text = "$chatName: Okay, thanks for your message!"
            replyMessage.textSize = 16f
            replyMessage.setTextColor(Color.parseColor("#222222"))
            replyMessage.setBackgroundColor(Color.parseColor("#E8EAF6"))
            replyMessage.setPadding(24, 24, 24, 24)

            val replyParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            replyParams.bottomMargin = 16
            replyMessage.layoutParams = replyParams

            messagesContainer.addView(replyMessage)

            etMessage.text.clear()
        }
    }
}