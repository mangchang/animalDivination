package com.example.kusoanimal;

import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 結果を表示する画面。
 *
 * - Intent で渡された RESULT_ID を元に
 *   results配列（文章）と images配列（画像）を表示する
 *
 * - ここで ResultUnlockStore.unlock() を呼ぶことで
 *   「この結果は一度見た」＝アンロック済みとして保存される
 */
public class ResultActivity extends AppCompatActivity {

    // RESULT_ID を受け取るキーを定数化して、Intent受け渡し時の打ち間違いを防ぐ
    private static final String EXTRA_RESULT_ID = "RESULT_ID";

    @Override
    public void onBackPressed() { }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_result);

        int resultId = getIntent().getIntExtra(EXTRA_RESULT_ID, -1);
        if (resultId < 0) {
            finish();
            return;
        }

        TextView label = findViewById(R.id.textView6);
        TextView result = findViewById(R.id.result);
        ImageView resultImage = findViewById(R.id.resultImage);
        Button end = findViewById(R.id.end);

        if (resultId == 5) {
            // 特定の結果IDのときだけ、見出し文言を差し替える
            label.setText(R.string.specialResult);
        }

        ResultUnlockStore.unlock(this, resultId);

        TypedArray resultArray = getResources().obtainTypedArray(R.array.results);
        TypedArray imageArray = getResources().obtainTypedArray(R.array.images);

        try {
            // 配列の範囲外アクセスを防ぎ、resources数とresultIdのズレがあっても安全に終了する
            if (resultId >= resultArray.length() || resultId >= imageArray.length()) {
                finish();
                return;
            }

            String resultStr = resultArray.getString(resultId);
            Drawable resultDrawable = imageArray.getDrawable(resultId);

            // nullが返っても画面表示が崩れにくいように、空文字と画像クリアで表示する
            result.setText(resultStr != null ? resultStr : "");
            resultImage.setImageDrawable(resultDrawable);
        } finally {
            // 途中でreturnしても必ずrecycleされるようにして、TypedArrayの解放漏れを防ぐ
            resultArray.recycle();
            imageArray.recycle();
        }

        end.setText(getString(R.string.oneMore));
        end.setOnClickListener(v -> {
            // メイン画面に戻ったあと、この結果画面が履歴に残らないようにしている
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}