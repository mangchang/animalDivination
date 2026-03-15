package com.example.kusoanimal;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class TipsActivity extends AppCompatActivity {

    public static final String EXTRA_FROM_HISTORY = "fromHistory";
    public static final String EXTRA_TIPS_ID = "tipsId";

    // ボタン連打制御で使うHandlerを1つだけ持ち、常にメインスレッドで遅延実行する
    private final Handler handler = new Handler(Looper.getMainLooper());

    // ランダム選択処理を専用オブジェクトにして、意図が分かりやすい形で使う
    private final Random random = new Random();

    @Override
    public void onBackPressed() { }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips);

        boolean fromHistory = getIntent().getBooleanExtra(EXTRA_FROM_HISTORY, false);

        TextView tips = findViewById(R.id.randomTips);
        TextView tipsNumber = findViewById(R.id.tipsNumber);
        Button nextTipsButton = findViewById(R.id.nextTipsButton);

        TypedArray tipsArray = getResources().obtainTypedArray(R.array.tips);
        TypedArray tipsNumberArray = getResources().obtainTypedArray(R.array.tipsNumber);

        try {
            // 2つの配列の件数がずれていても安全に扱えるよう、共通の最小件数を使う
            int availableCount = Math.min(tipsArray.length(), tipsNumberArray.length());
            if (availableCount <= 0) {
                finish();
                return;
            }

            int tipsId;

            if (fromHistory) {
                tipsId = getIntent().getIntExtra(EXTRA_TIPS_ID, -1);

                // 履歴から受け取ったIDが範囲外なら画面を閉じて不正表示を防ぐ
                if (tipsId < 0 || tipsId >= availableCount) {
                    finish();
                    return;
                }
            } else {
                // 利用可能件数の中からランダムに1件選ぶ
                tipsId = random.nextInt(availableCount);

                // 通常遷移時だけ「見たTips」として保存する
                TipsUnlockStore.unlock(this, tipsId);
            }

            String tipsStr = tipsArray.getString(tipsId);
            String tipsNumberStr = tipsNumberArray.getString(tipsId);

            // null が返っても画面表示が崩れないように空文字で表示する
            tips.setText(tipsStr != null ? tipsStr : "");
            tipsNumber.setText(tipsNumberStr != null ? tipsNumberStr : "");

        } finally {
            // 途中で return しても確実に TypedArray を解放する
            tipsArray.recycle();
            tipsNumberArray.recycle();
        }

        if (fromHistory) {
            // 履歴画面から来た場合は、この画面を閉じて一覧に戻る
            nextTipsButton.setText("一覧に戻る");
            nextTipsButton.setOnClickListener(v -> finish());
        } else {
            nextTipsButton.setText(getString(R.string.tipsNext));
            nextTipsButton.setOnClickListener(v -> {
                nextTipsButton.setEnabled(false);

                // ボタンを短時間だけ無効化して、二重タップによる多重遷移を防ぐ
                handler.postDelayed(() -> nextTipsButton.setEnabled(true), 300L);

                startActivity(new Intent(TipsActivity.this, QuestionActivity.class));
            });
        }
    }
}