package com.example.kusoanimal;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TipsActivity extends AppCompatActivity {

    public static final String EXTRA_FROM_HISTORY = "fromHistory";
    public static final String EXTRA_TIPS_ID = "tipsId";

    @Override
    public void onBackPressed() { }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips);

        // ✅ 履歴（Tips一覧）から来たか？
        boolean fromHistory = getIntent().getBooleanExtra(EXTRA_FROM_HISTORY, false);

        TypedArray tipsArray = getResources().obtainTypedArray(R.array.tips);
        TypedArray tipsNumberArray = getResources().obtainTypedArray(R.array.tipsNumber);

        int tipsId;

        if (fromHistory) {
            // ✅ 一覧から来た場合：選んだTipsを表示（なければ終了）
            tipsId = getIntent().getIntExtra(EXTRA_TIPS_ID, -1);
            if (tipsId < 0) {
                tipsArray.recycle();
                tipsNumberArray.recycle();
                finish();
                return;
            }
        } else {
            // ✅ 占い開始から来た場合：ランダム表示
            tipsId = (int) (Math.random() * tipsArray.length());

            // このTipsは「見た」のでアンロック保存（占い開始の時だけでOK）
            TipsUnlockStore.unlock(this, tipsId);
        }

        String tipsStr = tipsArray.getString(tipsId);
        String tipsNumberStr = tipsNumberArray.getString(tipsId);

        TextView tips = findViewById(R.id.randomTips);
        TextView tipsNumber = findViewById(R.id.tipsNumber);
        tips.setText(tipsStr);
        tipsNumber.setText(tipsNumberStr);

        tipsArray.recycle();
        tipsNumberArray.recycle();

        final Button nextTipsButton = findViewById(R.id.nextTipsButton);

        if (fromHistory) {
            // ✅ 履歴から来た場合は「一覧に戻る」
            nextTipsButton.setText("一覧に戻る");
            nextTipsButton.setOnClickListener(v -> finish());
        } else {
            // ✅ 通常は「次へ」→ 質問へ
            nextTipsButton.setText(getString(R.string.tipsNext));
            nextTipsButton.setOnClickListener(v -> {
                nextTipsButton.setEnabled(false);
                new Handler().postDelayed(() -> nextTipsButton.setEnabled(true), 300L);

                startActivity(new Intent(TipsActivity.this, QuestionActivity.class));
            });
        }
    }
}