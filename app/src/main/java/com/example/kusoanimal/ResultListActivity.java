package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResultListActivity extends AppCompatActivity {

    // 結果件数を1か所で管理して、ループ回数と表示内容を揃える
    private static final int RESULT_COUNT = 100;

    // Intentのキーを定数化して、他画面との受け渡しミスを防ぐ
    private static final String EXTRA_RESULT_ID = "RESULT_ID";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_list);

        LinearLayout container = findViewById(R.id.container);

        for (int i = 0; i < RESULT_COUNT; i++) {
            boolean unlocked = ResultUnlockStore.isUnlocked(this, i);

            Button b = new Button(this);

            // ボタンの表示文言を一目で分かる形にしている
            b.setText(unlocked ? "✅ 結果 " + (i + 1) : "🔒 結果 " + (i + 1));

            // ボタン同士が詰まりすぎないように余白を追加している
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            int margin = dpToPx(8);
            params.setMargins(0, 0, 0, margin);
            b.setLayoutParams(params);

            // 文字サイズを少し上げて一覧として押しやすくしている
            b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

            final int resultId = i;

            b.setOnClickListener(v -> {
                if (!ResultUnlockStore.isUnlocked(this, resultId)) {
                    // 未解放の結果を押したときは、遷移せずメッセージだけ表示する
                    Toast.makeText(this, "この結果はまだ解放されていません", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 解放済みの結果だけ詳細画面へ遷移する
                Intent intent = new Intent(this, ResultDetailActivity.class);
                intent.putExtra(EXTRA_RESULT_ID, resultId);
                startActivity(intent);
            });

            container.addView(b);
        }
    }

    // dp指定の余白を実際のpxに変換して、端末ごとの見た目差を減らしている
    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                getResources().getDisplayMetrics()
        );
    }
}