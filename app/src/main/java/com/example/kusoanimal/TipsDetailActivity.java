package com.example.kusoanimal;

import android.content.res.TypedArray;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TipsDetailActivity extends AppCompatActivity {

    // Intentのキーを定数化して、他画面との受け渡しミスを防ぐ
    private static final String EXTRA_TIPS_ID = "TIPS_ID";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips);

        int tipsId = getIntent().getIntExtra(EXTRA_TIPS_ID, -1);
        if (tipsId < 0 || !TipsUnlockStore.isUnlocked(this, tipsId)) {
            finish();
            return;
        }

        TextView tips = findViewById(R.id.randomTips);
        TextView tipsNumber = findViewById(R.id.tipsNumber);
        Button nextTipsButton = findViewById(R.id.nextTipsButton);

        TypedArray tipsArray = getResources().obtainTypedArray(R.array.tips);
        TypedArray tipsNumberArray = getResources().obtainTypedArray(R.array.tipsNumber);

        try {
            // 2つの配列の件数がずれていても安全に扱えるよう、共通の最小件数で範囲チェックする
            int availableCount = Math.min(tipsArray.length(), tipsNumberArray.length());
            if (tipsId >= availableCount) {
                finish();
                return;
            }

            String tipsStr = tipsArray.getString(tipsId);
            String tipsNumberStr = tipsNumberArray.getString(tipsId);

            // nullが返っても表示が崩れないように空文字で表示する
            tips.setText(tipsStr != null ? tipsStr : "");
            tipsNumber.setText(tipsNumberStr != null ? tipsNumberStr : "");

        } finally {
            // 途中でreturnしても確実にTypedArrayを解放する
            tipsArray.recycle();
            tipsNumberArray.recycle();
        }

        // 詳細表示では次の画面へ進ませず、この画面を閉じて戻る動きにしている
        nextTipsButton.setText("一覧に戻る");
        nextTipsButton.setOnClickListener(v -> finish());
    }
}