package com.example.kotlin

import android.content.res.TypedArray
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class TipsDetailActivity : AppCompatActivity() {

    companion object {
        // Intentのキーを定数化して、他画面との受け渡しミスを防いでいる
        private const val EXTRA_TIPS_ID = "TIPS_ID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)

        // 戻るボタンで前の画面へ戻れるようにしている
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        val tipsId = intent.getIntExtra(EXTRA_TIPS_ID, -1)
        if (tipsId < 0 || !TipsUnlockStore.isUnlocked(this, tipsId)) {
            finish()
            return
        }

        val tips: TextView = findViewById(R.id.randomTips)
        val tipsNumber: TextView = findViewById(R.id.tipsNumber)
        val nextTipsButton: Button = findViewById(R.id.nextTipsButton)

        val tipsArray: TypedArray = resources.obtainTypedArray(R.array.tips)
        val tipsNumberArray: TypedArray = resources.obtainTypedArray(R.array.tipsNumber)

        try {
            // 2つの配列の件数がずれていても安全に扱えるよう、共通の最小件数で範囲チェックする
            val availableCount = minOf(tipsArray.length(), tipsNumberArray.length())
            if (tipsId >= availableCount) {
                finish()
                return
            }

            val tipsStr = tipsArray.getString(tipsId)
            val tipsNumberStr = tipsNumberArray.getString(tipsId)

            // nullが返っても表示が崩れないように空文字で表示する
            tips.text = tipsStr ?: ""
            tipsNumber.text = tipsNumberStr ?: ""

        } finally {
            // 途中でreturnしても確実にTypedArrayを解放する
            tipsArray.recycle()
            tipsNumberArray.recycle()
        }

        // 詳細表示では次の画面へ進ませず、この画面を閉じて戻る動きにしている
        nextTipsButton.text = "一覧に戻る"
        nextTipsButton.setOnClickListener {
            finish()
        }
    }
}