package com.example.kusoanimal;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultDetailActivity extends AppCompatActivity {

    // Intentキーを定数化して、他クラスとの受け渡し時の打ち間違いを防ぐ
    private static final String EXTRA_RESULT_ID = "RESULT_ID";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_result);

        int resultId = getIntent().getIntExtra(EXTRA_RESULT_ID, -1);

        // IDが不正、またはアンロックされていない場合は画面を閉じて不正表示を防ぐ
        if (resultId < 0 || !ResultUnlockStore.isUnlocked(this, resultId)) {
            finish();
            return;
        }

        TextView label = findViewById(R.id.textView6);
        TextView result = findViewById(R.id.result);
        ImageView resultImage = findViewById(R.id.resultImage);
        Button end = findViewById(R.id.end);

        // 特定の結果IDのときだけ見出しテキストを変更する
        if (resultId == 5) {
            label.setText(R.string.specialResult);
        }

        TypedArray resultArray = getResources().obtainTypedArray(R.array.results);
        TypedArray imageArray = getResources().obtainTypedArray(R.array.images);

        try {
            // 配列サイズとresultIdのズレがあってもクラッシュしないように範囲チェックを行う
            if (resultId >= resultArray.length() || resultId >= imageArray.length()) {
                finish();
                return;
            }

            String resultStr = resultArray.getString(resultId);
            Drawable resultDrawable = imageArray.getDrawable(resultId);

            // nullが返った場合でも表示が崩れないよう安全にセットする
            result.setText(resultStr != null ? resultStr : "");
            resultImage.setImageDrawable(resultDrawable);
        } finally {
            // TypedArrayは使用後にrecycleして内部リソースを解放する
            resultArray.recycle();
            imageArray.recycle();
        }

        // 戻るボタンを「一覧画面に戻る」に変更し、押すとこの画面だけ閉じる
        end.setText("一覧画面に戻る");
        end.setOnClickListener(v -> finish());
    }
}