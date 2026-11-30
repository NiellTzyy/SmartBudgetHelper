package com.example.smartbudgethelper

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    private lateinit var btnHomeTab: Button
    private lateinit var btnHistoryTab: Button
    private lateinit var btnAboutTab: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        initViews()
        setupButtons()
    }

    private fun initViews() {
        btnHomeTab = findViewById(R.id.btnHomeTab)
        btnHistoryTab = findViewById(R.id.btnHistoryTab)
        btnAboutTab = findViewById(R.id.btnAboutTab)
    }

    private fun setupButtons() {
        btnHomeTab.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        btnHistoryTab.setOnClickListener {
            startActivity(Intent(this, SavedResultActivity::class.java))
            finish()
        }

        btnAboutTab.setOnClickListener {
            Toast.makeText(this, "You are already on About", Toast.LENGTH_SHORT).show()
        }
    }
}
