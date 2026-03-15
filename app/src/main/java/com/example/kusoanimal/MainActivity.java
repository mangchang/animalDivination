package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    public void onBackPressed() { }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final Button startButton = findViewById(R.id.start);
        final Button historyButton = findViewById(R.id.history);

        // 「占いスタート」→ TipsActivity
        startButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startButton.setEnabled(false);
                new Handler().postDelayed(() -> startButton.setEnabled(true), 1000L);

                Intent intent = new Intent(MainActivity.this, TipsActivity.class);
                startActivity(intent);
            }
        });

        // 「見直し」→ 選ぶ画面（HistoryMenuActivity）
        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryMenuActivity.class);
            startActivity(intent);
        });
    }
}