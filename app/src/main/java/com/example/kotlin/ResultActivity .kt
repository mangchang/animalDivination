package com.example.kotlin

import android.content.Intent
import android.content.res.TypedArray
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    companion object {
        private const val EXTRA_RESULT_ID = "RESULT_ID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_result)

        // 戻るボタンを無効化して、結果表示中に前画面へ戻らないようにしている
        onBackPressedDispatcher.addCallback(this) {
            // 何もしない
        }

        val resultId = intent.getIntExtra(EXTRA_RESULT_ID, -1)
        if (resultId < 0) {
            finish()
            return
        }

        val label: TextView = findViewById(R.id.textView6)
        val result: TextView = findViewById(R.id.result)
        val resultImage: ImageView = findViewById(R.id.resultImage)
        val end: Button = findViewById(R.id.end)

        if (resultId == 5) {
            // 特定の結果IDのときだけ見出し文言を差し替えている
            label.setText(R.string.specialResult)
        }

        // 一度表示した結果をアンロック済みとして保存している
        ResultUnlockStore.unlock(this, resultId)

        val resultArray: TypedArray = resources.obtainTypedArray(R.array.results)
        val imageArray: TypedArray = resources.obtainTypedArray(R.array.images)

        try {
            // 配列サイズとresultIdがずれていても安全に終了できるようにしている
            if (resultId >= resultArray.length() || resultId >= imageArray.length()) {
                finish()
                return
            }

            val resultStr = resultArray.getString(resultId)
            val resultDrawable: Drawable? = imageArray.getDrawable(resultId)

            // nullでも表示崩れしないように空文字とnullable画像で表示している
            result.text = resultStr ?: ""
            resultImage.setImageDrawable(resultDrawable)

        } finally {
            // 途中でreturnしてもTypedArrayを確実に解放している
            resultArray.recycle()
            imageArray.recycle()
        }

        end.text = getString(R.string.oneMore)
        end.setOnClickListener {
            // 結果画面を閉じたあと履歴に残さずメイン画面へ戻している
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}