package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class TipsListActivity : AppCompatActivity() {

    companion object {
        private const val TIPS_COUNT = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips_list)

        // 戻るボタンで前の画面へ戻れるようにしている
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        val container: LinearLayout = findViewById(R.id.container)

        for (i in 0 until TIPS_COUNT) {
            val unlocked = TipsUnlockStore.isUnlocked(this, i)

            val button = Button(this)
            button.text = if (unlocked) "✅ Tips ${i + 1}" else "🔒 Tips ${i + 1}"

            // ボタン同士が詰まりすぎないように下側へ余白を付けて見やすくしている
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            val margin = dpToPx(8)
            params.setMargins(0, 0, 0, margin)
            button.layoutParams = params

            // 一覧で押しやすいように文字サイズを少し大きめにしている
            button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)

            val tipsId = i
            button.setOnClickListener {
                if (!TipsUnlockStore.isUnlocked(this, tipsId)) {
                    // 未解放のTipsを押したときは、遷移せずメッセージだけ表示する
                    Toast.makeText(this, "このTipsはまだ見ていません", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // 解放済みのTipsだけ履歴表示モードで詳細画面へ遷移する
                val intent = Intent(this, TipsActivity::class.java)
                intent.putExtra(TipsActivity.EXTRA_FROM_HISTORY, true)
                intent.putExtra(TipsActivity.EXTRA_TIPS_ID, tipsId)
                startActivity(intent)
            }

            container.addView(button)
        }
    }

    // dp指定の余白を端末に応じたpxへ変換して、見た目の差を減らしている
    private fun dpToPx(dp: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp.toFloat(),
            resources.displayMetrics
        ).toInt()
    }
}