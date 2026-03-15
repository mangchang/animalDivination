package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TipsListActivity extends AppCompatActivity {

    private static final int TIPS_COUNT = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips_list);

        LinearLayout container = findViewById(R.id.container);

        for (int i = 0; i < TIPS_COUNT; i++) {
            boolean unlocked = TipsUnlockStore.isUnlocked(this, i);

            Button b = new Button(this);
            b.setText(unlocked ? ("✅ Tips " + (i + 1)) : ("🔒 Tips " + (i + 1)));

            final int tipsId = i;
            b.setOnClickListener(v -> {
                if (!TipsUnlockStore.isUnlocked(this, tipsId)) {
                    Toast.makeText(this, "このTipsはまだ見ていません", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(this, TipsActivity.class);
                intent.putExtra(TipsActivity.EXTRA_FROM_HISTORY, true);
                intent.putExtra(TipsActivity.EXTRA_TIPS_ID, tipsId); // ←選んだ番号
                startActivity(intent);
            });

            container.addView(b);
        }
    }
}