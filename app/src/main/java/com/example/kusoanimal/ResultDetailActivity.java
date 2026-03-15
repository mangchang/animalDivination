package com.example.kusoanimal;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 見直し詳細画面。
 * ResultListActivity から RESULT_ID を受け取り、
 * アンロック済みなら表示する。
 *
 * ※未アンロックのまま入ってきた（不正な遷移）場合は finish() で閉じる
 */
public class ResultDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 結果表示レイアウトをそのまま流用
        setContentView(R.layout.activity_result);

        // どの結果を表示するか受け取る
        int resultId = getIntent().getIntExtra("RESULT_ID", -1);

        // IDが不正 or アンロックされてないなら閉じる
        if (resultId < 0 || !ResultUnlockStore.isUnlocked(this, resultId)) {
            finish();
            return;
        }

        // 固定文言（textView6）を特定IDだけ差し替え
        TextView label = findViewById(R.id.textView6);
        if (resultId == 5) {
            label.setText(R.string.specialResult);
        }

        // resources から結果文章＆画像を取得
        TypedArray resultArray = getResources().obtainTypedArray(R.array.results);
        TypedArray imageArray = getResources().obtainTypedArray(R.array.images);

        String resultStr = resultArray.getString(resultId);
        Drawable resultDrawable = imageArray.getDrawable(resultId);

        // 表示
        TextView result = findViewById(R.id.result);
        ImageView resultImage = findViewById(R.id.resultImage);
        result.setText(resultStr);
        resultImage.setImageDrawable(resultDrawable);

        // recycle
        resultArray.recycle();
        imageArray.recycle();

        // ボタンの文言と動作を「一覧に戻る」にする
        Button end = findViewById(R.id.end);
        end.setText("一覧画面に戻る");
        end.setOnClickListener(v -> finish());
    }
}