package com.example.kusoanimal;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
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
            b.setText(unlocked ? "✅ Tips " + (i + 1) : "🔒 Tips " + (i + 1));

            // ボタン同士が詰まりすぎないように下側へ余白を付けて見やすくしている
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            int margin = dpToPx(8);
            params.setMargins(0, 0, 0, margin);
            b.setLayoutParams(params);

            // 一覧で押しやすいように文字サイズを少し大きめにしている
            b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

            final int tipsId = i;
            b.setOnClickListener(v -> {
                if (!TipsUnlockStore.isUnlocked(this, tipsId)) {
                    // 未解放のTipsを押したときは、遷移せずメッセージだけ表示する
                    Toast.makeText(this, "このTipsはまだ見ていません", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 解放済みのTipsだけ履歴表示モードで詳細画面へ遷移する
                Intent intent = new Intent(this, TipsActivity.class);
                intent.putExtra(TipsActivity.EXTRA_FROM_HISTORY, true);
                intent.putExtra(TipsActivity.EXTRA_TIPS_ID, tipsId);
                startActivity(intent);
            });

            container.addView(b);
        }
    }

    // dp指定の余白を端末に応じたpxへ変換して、見た目の差を減らしている
    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                getResources().getDisplayMetrics()
        );
    }
}