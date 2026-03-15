package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class ResultListActivity : AppCompatActivity() {

    companion object {
        // 結果件数を1か所で管理して、ループ回数と表示内容を揃えている
        private const val RESULT_COUNT = 100

        // Intentのキーを定数化して、他画面との受け渡しミスを防いでいる
        private const val EXTRA_RESULT_ID = "RESULT_ID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result_list)

        // 戻るボタンで前の画面へ戻れるようにしている
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        val container: LinearLayout = findViewById(R.id.container)

        for (i in 0 until RESULT_COUNT) {
            val unlocked = ResultUnlockStore.isUnlocked(this, i)

            val button = Button(this)

            // ボタンの表示文言を一目で分かる形にしている
            button.text = if (unlocked) "✅ 結果 ${i + 1}" else "🔒 結果 ${i + 1}"

            // ボタン同士が詰まりすぎないように余白を追加している
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            val margin = dpToPx(8)
            params.setMargins(0, 0, 0, margin)
            button.layoutParams = params

            // 文字サイズを少し上げて一覧として押しやすくしている
            button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)

            val resultId = i

            button.setOnClickListener {
                if (!ResultUnlockStore.isUnlocked(this, resultId)) {
                    // 未解放の結果を押したときは、遷移せずメッセージだけ表示する
                    Toast.makeText(this, "この結果はまだ解放されていません", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // 解放済みの結果だけ詳細画面へ遷移する
                val intent = Intent(this, ResultDetailActivity::class.java)
                intent.putExtra(EXTRA_RESULT_ID, resultId)
                startActivity(intent)
            }

            container.addView(button)
        }
    }

    // dp指定の余白を実際のpxに変換して、端末ごとの見た目差を減らしている
    private fun dpToPx(dp: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp.toFloat(),
            resources.displayMetrics
        ).toInt()
    }
}