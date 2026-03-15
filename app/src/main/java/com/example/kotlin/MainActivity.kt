package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 戻るボタン無効
        onBackPressedDispatcher.addCallback(this) {}

        val startButton: Button = findViewById(R.id.start)
        val historyButton: Button = findViewById(R.id.history)

        startButton.setOnClickListener {
            startButton.isEnabled = false

            handler.postDelayed({
                startButton.isEnabled = true
            }, 1000L)

            startActivity(Intent(this, TipsActivity::class.java))
        }

        historyButton.setOnClickListener {
            startActivity(Intent(this, HistoryMenuActivity::class.java))
        }
    }
}