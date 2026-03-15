package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class HistoryMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_history_menu)

        // 戻るボタンで前の画面へ戻れるようにしている
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        val tipsBtn: Button = findViewById(R.id.openTipsHistory)
        val resultsBtn: Button = findViewById(R.id.openResultHistory)

        tipsBtn.setOnClickListener {
            // Tipsの履歴一覧画面へ遷移する
            val intent = Intent(this, TipsListActivity::class.java)
            startActivity(intent)
        }

        resultsBtn.setOnClickListener {
            // 結果の履歴一覧画面へ遷移する
            val intent = Intent(this, ResultListActivity::class.java)
            startActivity(intent)
        }
    }
}