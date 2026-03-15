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

    @Override
    public void onBackPressed() { }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 結果表示レイアウトを表示
        setContentView(R.layout.activity_result);

        // どの結果を表示するかを受け取る
        int resultId = getIntent().getIntExtra("RESULT_ID", -1);
        if (resultId < 0) {
            // 受け取りミスなどの場合は終了
            finish();
            return;
        }

        // 固定文言（textView6）を特定IDだけ差し替え
        TextView label = findViewById(R.id.textView6);
        if (resultId == 5) {
            label.setText(R.string.specialResult);
        }

        // 「結果を見た」のでアンロック保存（永続化）
        ResultUnlockStore.unlock(this, resultId);

        // 結果文章＆画像をresourcesから取り出す
        TypedArray resultArray = getResources().obtainTypedArray(R.array.results);
        TypedArray imageArray = getResources().obtainTypedArray(R.array.images);

        String resultStr = resultArray.getString(resultId);
        Drawable resultDrawable = imageArray.getDrawable(resultId);

        // 画面のViewに表示
        TextView result = findViewById(R.id.result);
        ImageView resultImage = findViewById(R.id.resultImage);
        result.setText(resultStr);
        resultImage.setImageDrawable(resultDrawable);

        // 後片付け
        resultArray.recycle();
        imageArray.recycle();

        // 「終了」ボタン（メインに戻す）
        Button end = findViewById(R.id.end);
        end.setText(getString(R.string.oneMore));
        end.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}