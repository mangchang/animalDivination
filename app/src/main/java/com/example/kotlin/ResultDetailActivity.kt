package com.example.kotlin

import android.content.res.TypedArray
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class ResultDetailActivity : AppCompatActivity() {

    companion object {
        // Intentキーを定数化して、他クラスとの受け渡し時の打ち間違いを防いでいる
        private const val EXTRA_RESULT_ID = "RESULT_ID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_result)

        // 戻るボタンで前の画面へ戻れるようにしている
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        val resultId = intent.getIntExtra(EXTRA_RESULT_ID, -1)

        // IDが不正、またはアンロックされていない場合は画面を閉じて不正表示を防ぐ
        if (resultId < 0 || !ResultUnlockStore.isUnlocked(this, resultId)) {
            finish()
            return
        }

        val label: TextView = findViewById(R.id.textView6)
        val result: TextView = findViewById(R.id.result)
        val resultImage: ImageView = findViewById(R.id.resultImage)
        val end: Button = findViewById(R.id.end)

        // 特定の結果IDのときだけ見出しテキストを変更する
        if (resultId == 5) {
            label.setText(R.string.specialResult)
        }

        val resultArray: TypedArray = resources.obtainTypedArray(R.array.results)
        val imageArray: TypedArray = resources.obtainTypedArray(R.array.images)

        try {
            // 配列サイズとresultIdのズレがあってもクラッシュしないように範囲チェックを行う
            if (resultId >= resultArray.length() || resultId >= imageArray.length()) {
                finish()
                return
            }

            val resultStr = resultArray.getString(resultId)
            val resultDrawable: Drawable? = imageArray.getDrawable(resultId)

            // nullが返った場合でも表示が崩れないよう安全にセットする
            result.text = resultStr ?: ""
            resultImage.setImageDrawable(resultDrawable)

        } finally {
            // TypedArrayは使用後にrecycleして内部リソースを解放する
            resultArray.recycle()
            imageArray.recycle()
        }

        // 戻るボタンを「一覧画面に戻る」に変更し、押すとこの画面だけ閉じる
        end.text = "一覧画面に戻る"
        end.setOnClickListener {
            finish()
        }
    }
}