package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_menu);

        Button tipsBtn = findViewById(R.id.openTipsHistory);
        Button resultsBtn = findViewById(R.id.openResultHistory);

        tipsBtn.setOnClickListener(v -> {
            // Tipsの履歴一覧画面へ遷移する
            Intent intent = new Intent(HistoryMenuActivity.this, TipsListActivity.class);
            startActivity(intent);
        });

        resultsBtn.setOnClickListener(v -> {
            // 結果の履歴一覧画面へ遷移する
            Intent intent = new Intent(HistoryMenuActivity.this, ResultListActivity.class);
            startActivity(intent);
        });
    }
}