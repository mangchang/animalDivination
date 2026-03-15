package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 「見直し一覧」画面。
 * 100個の結果を一覧で表示し、
 * - アンロック済み → タップで詳細へ
 * - 未アンロック → タップしても「未解放」と表示して止める
 */
public class ResultListActivity extends AppCompatActivity {

    // 結果の数（results/images の数と一致させる）
    private static final int RESULT_COUNT = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_list);

        // ボタンを追加していく先のコンテナ
        LinearLayout container = findViewById(R.id.container);

        // 0〜99（100件）分、一覧を作る
        for (int i = 0; i < RESULT_COUNT; i++) {

            // アンロック済みか確認
            boolean unlocked = ResultUnlockStore.isUnlocked(this, i);

            // 動的にボタンを作る（レイアウトを毎回書かなくてOK）
            Button b = new Button(this);

            // 見た目を変える（✅ or 🔒）
            b.setText(unlocked ? ("✅ 結果 " + (i + 1)) : ("🔒 結果 " + (i + 1)));

            // クリックされた時に参照するため final にして保持
            final int resultId = i;

            // ボタンクリック時の処理
            b.setOnClickListener(v -> {
                // まだアンロックされてない場合は弾く
                if (!ResultUnlockStore.isUnlocked(this, resultId)) {
                    Toast.makeText(this, "この結果はまだ解放されていません", Toast.LENGTH_SHORT).show();
                    return;
                }

                // アンロック済みなら詳細画面へ遷移
                Intent intent = new Intent(this, ResultDetailActivity.class);
                intent.putExtra("RESULT_ID", resultId);
                startActivity(intent);
            });

            // 画面にボタンを追加
            container.addView(b);
        }
    }
}