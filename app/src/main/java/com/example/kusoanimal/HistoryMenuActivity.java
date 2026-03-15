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

        tipsBtn.setOnClickListener(v ->
                startActivity(new Intent(this, TipsListActivity.class)));

        resultsBtn.setOnClickListener(v ->
                startActivity(new Intent(this, ResultListActivity.class)));
    }
}