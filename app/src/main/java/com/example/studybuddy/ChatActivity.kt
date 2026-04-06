package com.example.studybuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ChatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val btnBackHome = findViewById<Button>(R.id.btnBackHomeChat)
        val btnJohnChat = findViewById<Button>(R.id.btnJohnChat)
        val btnAnnaChat = findViewById<Button>(R.id.btnAnnaChat)
        val btnStudyGroupChat = findViewById<Button>(R.id.btnStudyGroupChat)

        val etChatSearch = findViewById<EditText>(R.id.etChatSearch)
        val btnSearchChat = findViewById<Button>(R.id.btnSearchChat)
        val tvSearchResult = findViewById<TextView>(R.id.tvSearchResult)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        btnJohnChat.setOnClickListener {
            openConversation("John")
        }

        btnAnnaChat.setOnClickListener {
            openConversation("Anna")
        }

        btnStudyGroupChat.setOnClickListener {
            openConversation("Study Group")
        }

        btnSearchChat.setOnClickListener {
            val query = etChatSearch.text.toString().trim().lowercase()

            when {
                query.contains("john") -> {
                    tvSearchResult.text = "Chat found: John"
                    openConversation("John")
                }
                query.contains("anna") -> {
                    tvSearchResult.text = "Chat found: Anna"
                    openConversation("Anna")
                }
                query.contains("study") || query.contains("group") -> {
                    tvSearchResult.text = "Chat found: Study Group"
                    openConversation("Study Group")
                }
                query.isEmpty() -> {
                    tvSearchResult.text = "Enter a chat name"
                }
                else -> {
                    tvSearchResult.text = "No chat found"
                }
            }
        }
    }

    private fun openConversation(chatName: String) {
        val intent = Intent(this, ConversationActivity::class.java)
        intent.putExtra("chat_name", chatName)
        startActivity(intent)
    }
}