package com.example.kusoanimal;

import android.content.res.TypedArray;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TipsDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips); // 既存のTipsレイアウトを流用してもOK

        int tipsId = getIntent().getIntExtra("TIPS_ID", -1);
        if (tipsId < 0 || !TipsUnlockStore.isUnlocked(this, tipsId)) {
            finish();
            return;
        }

        TypedArray tipsArray = getResources().obtainTypedArray(R.array.tips);
        TypedArray tipsNumberArray = getResources().obtainTypedArray(R.array.tipsNumber);

        String tipsStr = tipsArray.getString(tipsId);
        String tipsNumberStr = tipsNumberArray.getString(tipsId);

        TextView tips = findViewById(R.id.randomTips);
        TextView tipsNumber = findViewById(R.id.tipsNumber);
        tips.setText(tipsStr);
        tipsNumber.setText(tipsNumberStr);

        tipsArray.recycle();
        tipsNumberArray.recycle();
    }
}